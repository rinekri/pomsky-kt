import org.jetbrains.kotlin.gradle.plugin.mpp.KotlinNativeTarget

plugins {
    id("pomsky.kmp-library")
}

kotlin {
    targets.withType<KotlinNativeTarget>().configureEach {
        binaries {
            executable {
                entryPoint = "com.rinekri.pomskykt.cli.main"
                baseName = "pomsky"
            }
        }
    }
}
