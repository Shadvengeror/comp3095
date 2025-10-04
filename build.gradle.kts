plugins {
    id("java")
    id("org.springframework.boot") version "3.5.5" apply false
    id("io.spring.dependency-management") version "1.1.7" apply false
}

group = "ca.gbc"
version = "1.0-SNAPSHOT"

subprojects{
    apply(plugin = "java")

    repositories{
        mavenCentral()
    }

    java{
        toolchain{
            languageVersion.set(JavaLanguageVersion.of(21))
        }
    }
}