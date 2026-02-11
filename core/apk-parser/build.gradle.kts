plugins {
    id("zepot.jvm.library")
}

dependencies {
    api(projects.core.model)
    implementation(libs.binary.resources)
    implementation(libs.bundletool)
}
