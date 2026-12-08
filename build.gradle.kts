import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
    kotlin("jvm")
    kotlin("plugin.compose")
    id("org.jetbrains.compose")
    //id("app.cash.sqldelight")
}

kotlin {
    compilerOptions {
        //freeCompilerArgs.add("-Xcontext-sensitive-resolution")
        //freeCompilerArgs.add("-Xcontext-parameters")
    }
}


group = "com.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    google()
}

val composeVersion = project.property("compose.version")
val material3: String by project
val icons: String by project
val datetime: String by project
val swing: String by project
val paging: String by project
val sqldelight: String by project
val ktor: String by project

dependencies {
    implementation(compose.desktop.currentOs)  // compose.desktop.common для библиотеки
    //implementation("org.jetbrains.compose.components:components-resources:$composeVersion")

    implementation("org.jetbrains.compose.material3:material3:$material3")
    //implementation("org.jetbrains.compose.material:material-icons-core:$icons")
    //implementation("org.jetbrains.compose.material:material-icons-extended:$icons")

    //implementation("org.jetbrains.kotlinx:kotlinx-coroutines-swing:$swing")
    //implementation("org.jetbrains.kotlinx:kotlinx-datetime:$datetime")

    //implementation("androidx.paging:paging-common:$paging")
    //implementation("androidx.paging:paging-compose:$paging")

    //implementation("app.cash.sqldelight:sqlite-driver:$sqldelight")
    //implementation("app.cash.sqldelight:coroutines-extensions:$sqldelight")
    //implementation("app.cash.sqldelight:androidx-paging3-extensions:$sqldelight")

    //implementation("io.ktor:ktor-client-cio:$ktor")
    //implementation("io.ktor:ktor-client-content-negotiation:$ktor")
    //implementation("io.ktor:ktor-serialization-gson:$ktor")
}

compose.desktop {
    application {
        mainClass = "MainKt"

        nativeDistributions {
            targetFormats(TargetFormat.Dmg, TargetFormat.Msi, TargetFormat.Deb)
            packageName = "DesktopProject"
            packageVersion = "1.0.0"
            //modules("java.instrument", "java.sql", "jdk.unsupported") //"java.management", "java.naming", "jdk.charsets"
            //vendor = "Me"
            //copyright = "©"
            //description = "Desktop Project"
            //windows {
            //    iconFile.set(File("icon.ico"))
            //    upgradeUuid = ""
            //    menuGroup = "Project"
            //}
        }
    }
}

//sqldelight {
//    databases {
//        create("Database") {
//            packageName = "database"
//        }
//    }
//}
