dependencies {
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation(Libs.eurekaClient)
}

dependencyManagement {
    imports {
        mavenBom(Libs.springCloudBom)
    }
}
