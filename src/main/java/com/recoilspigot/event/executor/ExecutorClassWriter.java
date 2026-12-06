package com.recoilspigot.event.executor;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;

/**
 * Writes the class file of an executor that calls one handler method directly:
 * <pre>
 * public final class ExecutorN implements EventExecutor {
 *     public void execute(Listener listener, Event event) {
 *         ((Owner) listener).handler((EventType) event);   // or Owner.handler((EventType) event) if static
 *     }
 * }
 * </pre>
 * The code has no branches, so the class needs no stack map frames; version 50 (Java 6) is used, which every Java
 * version from 8 on loads. Hand-written instead of using ASM to add no dependency to the API.
 */
final class ExecutorClassWriter {
    private static final int ACC_PUBLIC = 0x0001, ACC_FINAL = 0x0010, ACC_SUPER = 0x0020;
    private static final int ALOAD_0 = 0x2a, ALOAD_1 = 0x2b, ALOAD_2 = 0x2c, CHECKCAST = 0xc0, INVOKESPECIAL = 0xb7,
            INVOKEVIRTUAL = 0xb6, INVOKESTATIC = 0xb8, POP = 0x57, POP2 = 0x58, RETURN = 0xb1;

    private final ByteArrayOutputStream pool = new ByteArrayOutputStream();
    private final DataOutputStream poolOut = new DataOutputStream(this.pool);
    private final Map<String, Integer> entries = new HashMap<>();
    private int count = 1;

    private ExecutorClassWriter() {
    }

    static byte[] write(String internalName, Method method) {
        try {
            return new ExecutorClassWriter().build(internalName, method);
        } catch (IOException e) {
            throw new IllegalStateException(e); // ByteArrayOutputStream doesn't throw
        }
    }

    private byte[] build(String internalName, Method method) throws IOException {
        boolean isStatic = Modifier.isStatic(method.getModifiers());
        String owner = internal(method.getDeclaringClass());
        String parameter = internal(method.getParameterTypes()[0]);
        String descriptor = "(" + descriptor(method.getParameterTypes()[0]) + ")" + descriptor(method.getReturnType());

        int thisClass = this.classRef(internalName);
        int superClass = this.classRef("java/lang/Object");
        int executorInterface = this.classRef("org/bukkit/plugin/EventExecutor");
        int objectInit = this.methodRef("java/lang/Object", "<init>", "()V");
        int ownerClass = this.classRef(owner);
        int parameterClass = this.classRef(parameter);
        int handler = this.methodRef(owner, method.getName(), descriptor);
        int code = this.utf8("Code");
        int initName = this.utf8("<init>");
        int initDescriptor = this.utf8("()V");
        int executeName = this.utf8("execute");
        int executeDescriptor = this.utf8("(Lorg/bukkit/event/Listener;Lorg/bukkit/event/Event;)V");

        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        DataOutputStream out = new DataOutputStream(bytes);
        out.writeInt(0xCAFEBABE);
        out.writeShort(0); // minor
        out.writeShort(50); // major: Java 6, no stack map frames needed
        out.writeShort(this.count);
        this.poolOut.flush();
        out.write(this.pool.toByteArray());
        out.writeShort(ACC_PUBLIC | ACC_FINAL | ACC_SUPER);
        out.writeShort(thisClass);
        out.writeShort(superClass);
        out.writeShort(1);
        out.writeShort(executorInterface);
        out.writeShort(0); // fields
        out.writeShort(2); // methods

        // public <init>() { super(); }
        ByteArrayOutputStream init = new ByteArrayOutputStream();
        init.write(ALOAD_0);
        init.write(INVOKESPECIAL);
        u2(init, objectInit);
        init.write(RETURN);
        method(out, initName, initDescriptor, code, 1, 1, init.toByteArray());

        // public void execute(Listener listener, Event event)
        ByteArrayOutputStream execute = new ByteArrayOutputStream();
        if (!isStatic) {
            execute.write(ALOAD_1);
            execute.write(CHECKCAST);
            u2(execute, ownerClass);
        }
        execute.write(ALOAD_2);
        execute.write(CHECKCAST);
        u2(execute, parameterClass);
        execute.write(isStatic ? INVOKESTATIC : INVOKEVIRTUAL);
        u2(execute, handler);
        Class<?> returnType = method.getReturnType();
        if (returnType == long.class || returnType == double.class) {
            execute.write(POP2);
        } else if (returnType != void.class) {
            execute.write(POP);
        }
        execute.write(RETURN);
        method(out, executeName, executeDescriptor, code, 2, 3, execute.toByteArray());

        out.writeShort(0); // class attributes
        out.flush();
        return bytes.toByteArray();
    }

    private static void method(DataOutputStream out, int name, int descriptor, int codeName, int maxStack, int maxLocals, byte[] code) throws IOException {
        out.writeShort(ACC_PUBLIC);
        out.writeShort(name);
        out.writeShort(descriptor);
        out.writeShort(1); // attributes: Code
        out.writeShort(codeName);
        out.writeInt(2 + 2 + 4 + code.length + 2 + 2);
        out.writeShort(maxStack);
        out.writeShort(maxLocals);
        out.writeInt(code.length);
        out.write(code);
        out.writeShort(0); // exception table
        out.writeShort(0); // code attributes
    }

    private static void u2(ByteArrayOutputStream out, int value) {
        out.write((value >>> 8) & 0xff);
        out.write(value & 0xff);
    }

    // ------------------------------------------------------------------ constant pool

    private int utf8(String value) throws IOException {
        Integer index = this.entries.get("U" + value);
        if (index != null) return index;
        this.poolOut.writeByte(1);
        this.poolOut.writeUTF(value); // modified UTF-8, as class files use
        return this.add("U" + value);
    }

    private int classRef(String internalName) throws IOException {
        Integer index = this.entries.get("C" + internalName);
        if (index != null) return index;
        int name = this.utf8(internalName);
        this.poolOut.writeByte(7);
        this.poolOut.writeShort(name);
        return this.add("C" + internalName);
    }

    private int nameAndType(String name, String descriptor) throws IOException {
        String key = "N" + name + ":" + descriptor;
        Integer index = this.entries.get(key);
        if (index != null) return index;
        int nameIndex = this.utf8(name);
        int descriptorIndex = this.utf8(descriptor);
        this.poolOut.writeByte(12);
        this.poolOut.writeShort(nameIndex);
        this.poolOut.writeShort(descriptorIndex);
        return this.add(key);
    }

    private int methodRef(String owner, String name, String descriptor) throws IOException {
        String key = "M" + owner + "." + name + descriptor;
        Integer index = this.entries.get(key);
        if (index != null) return index;
        int ownerIndex = this.classRef(owner);
        int nat = this.nameAndType(name, descriptor);
        this.poolOut.writeByte(10);
        this.poolOut.writeShort(ownerIndex);
        this.poolOut.writeShort(nat);
        return this.add(key);
    }

    private int add(String key) {
        int index = this.count++;
        this.entries.put(key, index);
        return index;
    }

    // ------------------------------------------------------------------ descriptors

    private static String internal(Class<?> type) {
        return type.getName().replace('.', '/');
    }

    static String descriptor(Class<?> type) {
        if (type == void.class) return "V";
        if (type == boolean.class) return "Z";
        if (type == byte.class) return "B";
        if (type == char.class) return "C";
        if (type == short.class) return "S";
        if (type == int.class) return "I";
        if (type == long.class) return "J";
        if (type == float.class) return "F";
        if (type == double.class) return "D";
        if (type.isArray()) return type.getName().replace('.', '/');
        return "L" + internal(type) + ";";
    }
}
