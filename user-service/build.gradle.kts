dependencies {
    implementation(Libs.springBootStarterWeb)
    implementation(Libs.eurekaClient)
}

dependencyManagement {
    imports {
        mavenBom(Libs.springCloudBom)
    }
}
