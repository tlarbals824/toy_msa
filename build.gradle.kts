allprojects {
    group = "com.sim"
    version = "0.0.1-SNAPSHOT"

    repositories {
        mavenCentral()
    }
}

subprojects {
    apply(plugin = "spring-boot-conventions")
}
