import com.varabyte.kobweb.gradle.application.util.configAsKobwebApplication
import kotlinx.html.link
import java.lang.module.ModuleFinder.compose

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kobweb.application)
    alias(libs.plugins.kobwebx.markdown)
}

group = "com.futurions.portfolio"
version = "1.0-SNAPSHOT"

kobweb {
    app {
        index {
            head.add {
                link(rel = "stylesheet", href = "/styles/global.css")

                link(rel = "preconnect", href = "https://fonts.googleapis.com")
                link(rel = "preconnect", href = "https://fonts.gstatic.com") { attributes["crossorigin"] = "" }
                link(
                    href = "https://fonts.googleapis.com/css2?family=Roboto&display=swap",
                    rel = "stylesheet"
                )

                link(
                    href = "https://fonts.googleapis.com/css2?" +
                            "family=DM+Sans:ital,opsz,wght@0,9..40,100..1000;1,9..40,100..1000&" +
                            "family=JetBrains+Mono:ital,wght@0,100..800;1,100..800&" +
                            "family=Share+Tech+Mono&" +
                            "family=VT323&display=swap",
                    rel = "stylesheet"
                )


            }
        }
    }
}

kotlin {
    configAsKobwebApplication("portfolio")

    sourceSets {
        commonMain.dependencies {
            implementation(libs.compose.runtime)
        }
        jsMain.dependencies {
            implementation(libs.compose.html.core)
            implementation(libs.kobweb.core)
            implementation(libs.kobweb.silk)
            implementation(libs.silk.foundation)
            implementation(libs.silk.icons.fa)
            implementation(libs.kobwebx.markdown)
            implementation("com.varabyte.kobweb:kobweb-compose:0.23.3")
        }
    }
}
