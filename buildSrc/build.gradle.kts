import java.util.Properties

plugins {
    `kotlin-dsl`
}

repositories {
    mavenCentral()
    gradlePluginPortal()
}

// 루트 gradle.properties 파일 읽기
val props = Properties().apply {
    file("../gradle.properties").inputStream().use { load(it) }
}

dependencies {
    implementation("org.jetbrains.kotlin:kotlin-gradle-plugin:${props["kotlinVersion"]}")
    implementation("org.jetbrains.kotlin:kotlin-allopen:${props["kotlinVersion"]}")
    implementation("org.springframework.boot:spring-boot-gradle-plugin:${props["springBootVersion"]}")
    implementation("io.spring.gradle:dependency-management-plugin:${props["springDependencyManagementVersion"]}")
}
