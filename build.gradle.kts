plugins {
    `java-library`
    `maven-publish`
}

group = "com.recoilspigot"
version = "1.8.8-R0.1-SNAPSHOT"

repositories {
    mavenCentral()
    maven(url = "https://oss.sonatype.org/content/groups/public")
    maven(url = "https://hub.spigotmc.org/nexus/content/groups/public")
}

java {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.release = 8
}

java {
    withSourcesJar()
    withJavadocJar()
}

val adventureVersion = "4.24.0" // PandaSpigot - Adventure

dependencies {
    api("commons-lang:commons-lang:2.6")
    api("org.avaje:ebean:2.8.1")
    api("com.googlecode.json-simple:json-simple:1.1.1") {
        isTransitive = false
    }
    api("org.yaml:snakeyaml:1.33") // RecoilSpigot - Update SnakeYAML - 1.15 rejected emoji and other characters outside the BMP
    api("net.md-5:bungeecord-chat:1.8-SNAPSHOT")
    // PandaSpigot start - Adventure
    api("net.kyori:adventure-api:$adventureVersion")
    api("net.kyori:adventure-text-minimessage:$adventureVersion")
    api("net.kyori:adventure-text-serializer-legacy:$adventureVersion")
    api("net.kyori:adventure-text-serializer-gson:$adventureVersion")
    api("net.kyori:adventure-text-serializer-plain:$adventureVersion")
    // PandaSpigot end
    compileOnlyApi("net.sf.trove4j:trove4j:3.0.3") // provided by server

    // bundled with Minecraft, should be kept in sync
    api("com.google.guava:guava:17.0")
    api("com.google.code.gson:gson:2.2.4")
    api("org.slf4j:slf4j-api:1.7.35") // PandaSpigot - Add SLF4J Logger

    // testing
    testImplementation("junit:junit:4.12")
    testImplementation("org.hamcrest:hamcrest-library:1.3")
    testImplementation("net.sf.trove4j:trove4j:3.0.3") // required by tests
}

tasks {
    val generateApiVersioningFile = register("generateApiVersioningFile") {
        val projectVersion = project.version
        val pomProps = layout.buildDirectory.file("pom.properties")

        inputs.property("version", projectVersion)
        outputs.file(pomProps)

        doLast {
            pomProps.get().asFile.writeText("version=$projectVersion")
        }
    }

    jar {
        from(generateApiVersioningFile.map { it.outputs.files.singleFile }) {
            into("META-INF/maven/${project.group}/${project.name.lowercase()}")
        }

        manifest {
            attributes(
                "Automatic-Module-Name" to "org.bukkit"
            )
        }
    }

    withType<Javadoc> {
        (options as StandardJavadocDocletOptions).let {
            // hide warnings
            it.addBooleanOption("Xdoclint:none", true)
            it.addStringOption("Xmaxwarns", "1")

            it.links(
                "https://guava.dev/releases/17.0/api/docs/",
                "https://javadoc.io/doc/org.yaml/snakeyaml/1.33/", // RecoilSpigot - Update SnakeYAML
                "https://javadoc.io/doc/com.google.code.gson/gson/2.2.4/",
                "https://repo.hpfxd.com/javadoc/releases/net/md-5/bungeecord-chat/1.8-SNAPSHOT/raw/",
                "https://javadoc.io/doc/org.slf4j/slf4j-api/1.7.35/", // PandaSpigot - Add SLF4J Logger
                // PandaSpigot start - Adventure
                "https://jd.advntr.dev/api/$adventureVersion/",
                "https://jd.advntr.dev/text-minimessage/$adventureVersion/",
                "https://jd.advntr.dev/text-serializer-gson/$adventureVersion/",
                "https://jd.advntr.dev/text-serializer-legacy/$adventureVersion/",
                "https://jd.advntr.dev/text-serializer-plain/$adventureVersion/",
                // PandaSpigot end
            )
        }
    }
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])
            versionMapping {
                usage("java-api") {
                    fromResolutionOf("runtimeClasspath")
                }
            }

            pom {
                description.set(project.description)
                name.set(project.name)
                // RecoilSpigot - keep the project version (1.8.8-R0.1-SNAPSHOT) on CI too: it's what plugins depend on
                // RecoilSpigot - PandaSpigot url/developer/scm metadata removed, add RecoilSpigot's once it has a public repository

                licenses {
                    license {
                        name.set("GPL-v3.0")
                        url.set("https://www.gnu.org/licenses/gpl-3.0.txt")
                    }
                }
            }
        }
    }

    // RecoilSpigot start - publish to a configurable repository instead of PandaSpigot's
    val repoUrl = System.getenv("REPO_URL") ?: findProperty("repository.recoilspigot.url") as String?
    val repoUsername = System.getenv("REPO_USERNAME") ?: findProperty("repository.recoilspigot.username") as String?
    if (repoUrl != null && repoUsername != null) { // don't declare repository if url/username not declared
        repositories {
            maven {
                name = "recoilspigot-repo"
                url = uri(repoUrl)

                credentials {
                    username = repoUsername
                    password = System.getenv("REPO_PASSWORD") ?: findProperty("repository.recoilspigot.password") as String?
                }
            }
        }
    }

    // GitHub Packages: GITHUB_REPOSITORY/GITHUB_ACTOR/GITHUB_TOKEN are set by GitHub Actions; locally use
    // -Pgithub.repository=owner/repo -Pgpr.user=... -Pgpr.key=<token with write:packages>
    val githubRepository = System.getenv("GITHUB_REPOSITORY") ?: findProperty("github.repository") as String?
    if (githubRepository != null) {
        repositories {
            maven {
                name = "GitHubPackages"
                url = uri("https://maven.pkg.github.com/$githubRepository")

                credentials {
                    username = System.getenv("GITHUB_ACTOR") ?: findProperty("gpr.user") as String?
                    password = System.getenv("GITHUB_TOKEN") ?: findProperty("gpr.key") as String?
                }
            }
        }
    }
    // RecoilSpigot end
}
