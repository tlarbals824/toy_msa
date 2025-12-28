dependencies {
    implementation(Libs.eurekaServer)
}

dependencyManagement {
    imports {
        mavenBom(Libs.springCloudBom)
    }
}
