plugins {
    `java-library`
    id("io.papermc.paperweight.userdev") version "2.0.0-beta.18"
    id("xyz.jpenilla.run-paper") version "3.0.0-beta.1"
}

group = project.findProperty("maven_group") as String
version = project.findProperty("plugin_version") as String

val minecraftVersion = project.findProperty("minecraft_version") as String
val javaVersion = (project.findProperty("java_version") as String).toInt()

base {
    archivesName.set(project.findProperty("archives_name") as String + "-$minecraftVersion")
}

java {
    toolchain.languageVersion = JavaLanguageVersion.of(javaVersion)
}

dependencies {
    paperweight.paperDevBundle("$minecraftVersion-R0.1-SNAPSHOT")
    compileOnly(files("libs/animal_pen-paper-1.21.8-1.3.7.jar"))
}

tasks {
    compileJava {
        options.release = javaVersion
    }
    javadoc {
        options.encoding = Charsets.UTF_8.name()
    }
    runServer {
        runDirectory.set(layout.projectDirectory.dir("run/$minecraftVersion"))
    }
}

tasks.processResources {
    filesMatching("paper-plugin.yml") {
        expand(
            "apiVersion" to minecraftVersion,
            "pluginVersion" to version,
        )
    }
}

val resourcePack = tasks.register<Zip>("resourcePack") {
    group = "build"
    archiveBaseName.set("9lives_resource_pack")
    archiveVersion.set("$version")
    archiveExtension.set("zip")

    from("src/main/resources/9lives_resource_pack")
}