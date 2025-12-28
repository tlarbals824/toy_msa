plugins {
    kotlin("jvm")
    kotlin("plugin.spring")
    id("org.springframework.boot")
    id("io.spring.dependency-management")
}

val javaVersion: String by project

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(javaVersion.toInt())
    }
}

dependencies {
    implementation(Libs.springBootStarter)
    implementation(Libs.kotlinReflect)
    testImplementation(Libs.springBootStarterTest)
    testImplementation(Libs.kotlinTestJunit5)
    testRuntimeOnly(Libs.junitPlatformLauncher)
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict")
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}
