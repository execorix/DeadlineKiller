import io.gitlab.arturbosch.detekt.Detekt

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.hiltAndroid) apply false
    alias(libs.plugins.kotlinKsp) apply false
    id("io.gitlab.arturbosch.detekt") version("1.23.6")
}


allprojects {
    apply(plugin = "io.gitlab.arturbosch.detekt")
    detekt {
        config.setFrom(file("$projectDir/config/detekt-config.yml"))
        buildUponDefaultConfig = true
        allRules = false
        autoCorrect = true
        parallel = true

    }
    tasks.withType<Detekt>().configureEach {
        reports {
            html.required.set(true)
            html.outputLocation.set(file("build/reports/detekt.html"))

            txt.required.set(true)
            txt.outputLocation.set(file("build/reports/detekt.txt"))

            // Enable the generation of a Markdown (MD) report
            md.required.set(true)
            md.outputLocation.set(file("build/reports/detekt.md"))
        }
    }
    

}
dependencies {
    detektPlugins("io.nlopez.compose.rules:detekt:0.6.8")

}

