plugins {
    id("zepot.jvm.library")
}

dependencies {
    api(projects.core.model)
    implementation(libs.apk.parser)
    implementation(libs.bundletool)
}
