package com.recoilspigot.event.executor;

import org.bukkit.event.Event;
import org.bukkit.event.EventException;
import org.bukkit.event.Listener;
import org.bukkit.plugin.EventExecutor;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Builds the {@link EventExecutor} that calls an {@code @EventHandler} method.
 * <p>
 * Bukkit calls handlers with reflection ({@link Method#invoke}), which checks access and boxes the argument in a new
 * array on every call. When the server enables fast executors ({@code performance.fastEventExecutors} in
 * recoilspigot.yml), each public handler of a public class instead gets a small generated class that calls the method
 * directly, and other handlers get a {@link MethodHandle}. Behaviour is the same: the executor ignores events of other
 * classes, and anything the handler throws is wrapped in an {@link EventException}.
 * <p>
 * This is used by the plugin loader; plugins don't need to call it.
 */
public final class EventExecutors {
    private static final Logger LOGGER = Logger.getLogger(EventExecutors.class.getName());
    private static final AtomicInteger IDS = new AtomicInteger();
    private static final Map<ClassLoader, WeakReference<GeneratedClassLoader>> LOADERS = new WeakHashMap<>();
    private static volatile boolean fast;

    private EventExecutors() {
    }

    /**
     * Enables or disables fast executors for the listeners registered from now on. Set by the server from its
     * configuration.
     *
     * @param enabled whether to generate executors instead of using reflection
     */
    public static void setFast(boolean enabled) {
        fast = enabled;
    }

    /**
     * @return whether listeners registered now get fast executors
     */
    public static boolean isFast() {
        return fast;
    }

    /**
     * Creates the executor for an event handler method.
     *
     * @param method     the handler: one parameter of type {@code eventClass}, already made accessible
     * @param eventClass the event class the handler listens to
     * @return an executor that calls {@code method} for events of {@code eventClass} (or subclasses)
     */
    public static EventExecutor create(Method method, Class<? extends Event> eventClass) {
        if (fast) {
            try {
                if (canGenerate(method)) {
                    return new Checked(generate(method), eventClass);
                }
                return new Handle(method, eventClass);
            } catch (Throwable throwable) {
                LOGGER.log(Level.FINE, "Could not build a fast executor for " + method + ", using reflection", throwable);
            }
        }
        return new Reflective(method, eventClass);
    }

    // ------------------------------------------------------------------ executors

    /** The original Bukkit executor. */
    static final class Reflective implements EventExecutor {
        private final Method method;
        private final Class<? extends Event> eventClass;

        Reflective(Method method, Class<? extends Event> eventClass) {
            this.method = method;
            this.eventClass = eventClass;
        }

        @Override
        public void execute(Listener listener, Event event) throws EventException {
            try {
                if (!this.eventClass.isAssignableFrom(event.getClass())) {
                    return;
                }
                this.method.invoke(listener, event);
            } catch (InvocationTargetException ex) {
                throw new EventException(ex.getCause());
            } catch (Throwable t) {
                throw new EventException(t);
            }
        }
    }

    /** Adds the event class check and the exception wrapping to a generated caller. */
    static final class Checked implements EventExecutor {
        private final EventExecutor caller;
        private final Class<? extends Event> eventClass;

        Checked(EventExecutor caller, Class<? extends Event> eventClass) {
            this.caller = caller;
            this.eventClass = eventClass;
        }

        @Override
        public void execute(Listener listener, Event event) throws EventException {
            if (!this.eventClass.isAssignableFrom(event.getClass())) {
                return;
            }
            try {
                this.caller.execute(listener, event);
            } catch (Throwable t) {
                throw new EventException(t);
            }
        }
    }

    /** For handlers a generated class can't call: not public, in a non-public class or declared by an interface. */
    static final class Handle implements EventExecutor {
        private final MethodHandle handle;
        private final Class<? extends Event> eventClass;

        Handle(Method method, Class<? extends Event> eventClass) throws IllegalAccessException {
            MethodHandle handle = MethodHandles.lookup().unreflect(method); // the method is already accessible
            if (Modifier.isStatic(method.getModifiers())) {
                handle = MethodHandles.dropArguments(handle, 0, Object.class);
            }
            this.handle = handle.asType(MethodType.methodType(void.class, Object.class, Object.class));
            this.eventClass = eventClass;
        }

        @Override
        public void execute(Listener listener, Event event) throws EventException {
            if (!this.eventClass.isAssignableFrom(event.getClass())) {
                return;
            }
            try {
                this.handle.invokeExact((Object) listener, (Object) event);
            } catch (Throwable t) {
                throw new EventException(t);
            }
        }
    }

    // ------------------------------------------------------------------ class generation

    static boolean canGenerate(Method method) {
        Class<?> owner = method.getDeclaringClass();
        Class<?> parameter = method.getParameterTypes()[0];
        return Modifier.isPublic(method.getModifiers())
                && Modifier.isPublic(owner.getModifiers())
                && Modifier.isPublic(parameter.getModifiers())
                && !owner.isInterface()
                && !owner.isArray()
                && owner.getClassLoader() != null;
    }

    private static EventExecutor generate(Method method) throws ReflectiveOperationException {
        Class<?> owner = method.getDeclaringClass();
        String name = "com.recoilspigot.event.executor.generated.Executor" + IDS.incrementAndGet();
        byte[] bytes = ExecutorClassWriter.write(name.replace('.', '/'), method);
        Class<?> generated = loader(owner.getClassLoader()).define(name, bytes);
        return (EventExecutor) generated.getConstructor().newInstance();
    }

    private static synchronized GeneratedClassLoader loader(ClassLoader parent) {
        WeakReference<GeneratedClassLoader> reference = LOADERS.get(parent);
        GeneratedClassLoader loader = reference == null ? null : reference.get();
        if (loader == null) {
            loader = new GeneratedClassLoader(parent);
            // weak: the generated classes keep their loader alive while their listeners are registered, and the
            // plugin's class loader can be collected after it is disabled
            LOADERS.put(parent, new WeakReference<>(loader));
        }
        return loader;
    }

    /** Defines the generated classes with the handler's class loader as parent, so they can see the plugin's classes. */
    static final class GeneratedClassLoader extends ClassLoader {
        GeneratedClassLoader(ClassLoader parent) {
            super(parent);
        }

        Class<?> define(String name, byte[] bytes) {
            return this.defineClass(name, bytes, 0, bytes.length);
        }
    }
}
