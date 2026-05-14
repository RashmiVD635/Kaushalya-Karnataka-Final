plugins {
    kotlin("js")
}

kotlin {
    js(IR) {
        binaries.executable()
        moduleName = "index"
        nodejs()
    }
}
