object Libs {
    // Spring Boot
    const val springBootStarter = "org.springframework.boot:spring-boot-starter"
    const val springBootStarterWeb = "org.springframework.boot:spring-boot-starter-web"
    const val springBootStarterActuator = "org.springframework.boot:spring-boot-starter-actuator"
    const val springBootStarterValidation = "org.springframework.boot:spring-boot-starter-validation"
    const val springBootStarterTest = "org.springframework.boot:spring-boot-starter-test"

    // Spring Cloud
    val springCloudBom = "org.springframework.cloud:spring-cloud-dependencies:${Versions.springCloud}"
    const val eurekaServer = "org.springframework.cloud:spring-cloud-starter-netflix-eureka-server"
    const val eurekaClient = "org.springframework.cloud:spring-cloud-starter-netflix-eureka-client"

    // Kotlin
    const val kotlinReflect = "org.jetbrains.kotlin:kotlin-reflect"
    const val kotlinTestJunit5 = "org.jetbrains.kotlin:kotlin-test-junit5"

    // Test
    const val junitPlatformLauncher = "org.junit.platform:junit-platform-launcher"
}
