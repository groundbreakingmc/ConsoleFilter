plugins {
    id("java")
    id("com.gradleup.shadow") version "9.2.2"
}

group = "com.github.groundbreakingmc"
version = "1.0"

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
    maven("https://oss.sonatype.org/content/repositories/snapshots")
    maven("https://jitpack.io/")
}

dependencies {
    compileOnly("com.destroystokyo.paper:paper-api:1.16.5-R0.1-SNAPSHOT")
    compileOnly("net.md-5:bungeecord-api:1.21-R0.3")
    compileOnly("com.velocitypowered:velocity-api:3.4.0-SNAPSHOT")

    // https://github.com/groundbreakingmc/MyLib
    implementation("com.github.groundbreakingmc:MyLib:e2865d2b19")

    // https://logging.apache.org/log4j/2.x/
    compileOnly("org.apache.logging.log4j:log4j-core:2.25.2")
    compileOnly("org.apache.logging.log4j:log4j-api:2.25.2")
}

java.toolchain {
    languageVersion = JavaLanguageVersion.of(21)
}

tasks {
    withType<JavaCompile> {
        options.encoding = "UTF-8"
    }

    shadowJar {
        relocate("com.github.groundbreakingmc.mylib", "com.github.groundbreakingmc.consolefilter.libs.mylib")
        minimize()
    }

    build {
        dependsOn(shadowJar)
    }
}
