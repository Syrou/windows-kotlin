import java.security.MessageDigest
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import org.jetbrains.kotlin.gradle.plugin.mpp.NativeBuildType

plugins {
    kotlin("multiplatform") version "2.4.21" apply false
}

val about = "Windows' Win32 and WinRT API for Kotlin/Native, generated from Windows' metadata"
val site = "https://github.com/Syrou/windows-kotlin"
val modules = file("windows/modules.txt").readLines().map { it.split('\t') }
val nupkgs = mapOf(
    "microsoft.windows.sdk.win32metadata:71.0.37-preview" to "fdc95c25641c6d69e9766408b328f9e4c3d1e63a0a319277bcdb9e4550496e45",
    "microsoft.windows.sdk.contracts:10.0.28000.2705" to "a6788a9e0c46354200576c48ae27371d5e188ad1a6417baff896fd7eaf510771",
)

fun Project.native(block: KotlinMultiplatformExtension.() -> Unit) {
    apply(plugin = "org.jetbrains.kotlin.multiplatform")
    configure<KotlinMultiplatformExtension> {
        mingwX64()
        block()
    }
}

fun Project.library(summary: String, needs: List<String>) {
    native {
        sourceSets.commonMain.dependencies {
            for (name in needs) api(project(":$name"))
        }
    }
    apply(plugin = "maven-publish")
    group = "io.github.syrou"
    val javadoc = tasks.register<Jar>("javadocJar") {
        archiveClassifier = "javadoc"
    }
    configure<PublishingExtension> {
        repositories.maven(rootDir.resolve("build/repo"))
        publications.withType<MavenPublication> {
            artifact(javadoc)
            pom {
                name = project.name
                description = summary
                url = site
                licenses {
                    license {
                        name = "MIT"
                        url = "https://opensource.org/licenses/MIT"
                    }
                    license {
                        name = "Apache-2.0"
                        url = "https://www.apache.org/licenses/LICENSE-2.0.txt"
                    }
                }
                developers {
                    developer {
                        id = "syrou"
                        name = "Syrou"
                        url = "https://github.com/Syrou"
                    }
                }
                scm {
                    url = site
                }
            }
        }
    }
    providers.gradleProperty("signingKey").orNull?.let { key ->
        apply(plugin = "signing")
        configure<SigningExtension> {
            useInMemoryPgpKeys(key, providers.gradleProperty("signingPassword").get())
            sign(the<PublishingExtension>().publications)
        }
        tasks.withType<AbstractPublishToMaven>().configureEach {
            dependsOn(tasks.withType<Sign>())
        }
    }
}

project(":metadata").native {}

project(":bindgen").native {
    mingwX64 {
        binaries.executable(listOf(NativeBuildType.RELEASE)) {
            entryPoint = "windows.bindgen.main"
        }
    }
    sourceSets.commonMain.dependencies {
        implementation(project(":metadata"))
    }
}

project(":windows-runtime").library("$about: the runtime every namespace module uses", emptyList())
for ((name, namespaces, needs) in modules) {
    project(":$name").library("$about: ${namespaces.replace(",", ", ")}", listOf("windows-runtime") + needs.split(',').filter { it.isNotEmpty() })
}
project(":windows") {
    library(about, modules.map { it[0] })
    val empty = layout.buildDirectory.dir("aggregate")
    val aggregate = tasks.register("aggregate") {
        outputs.dir(empty)
        doLast {
            empty.get().file("Windows.kt").asFile.writeText("package windows\n")
        }
    }
    configure<KotlinMultiplatformExtension> {
        sourceSets.commonMain {
            kotlin.srcDir(aggregate)
        }
    }
}

val nuget = configurations.create("nuget")
dependencies {
    for (id in nupkgs.keys) nuget("nuget:$id@nupkg")
}

tasks.register<Exec>("generate") {
    val bindgen = project(":bindgen").the<KotlinMultiplatformExtension>().mingwX64().binaries.getExecutable(NativeBuildType.RELEASE)
    dependsOn(bindgen.linkTaskProvider)
    executable(bindgen.outputFile)
    doFirst {
        val packages = nuget.files.toList()
        check(packages.map { sha256(it) } == nupkgs.values.toList()) { "the NuGet packages are not the ones build.gradle.kts pins" }
        delete("windows")
        args("--out", file("windows"))
        args(packages.flatMap { nupkg -> zipTree(nupkg).matching { include("**/*.winmd") }.files.sortedBy { it.name } })
    }
}

fun sha256(file: File) = MessageDigest.getInstance("SHA-256").digest(file.readBytes()).joinToString("") { "%02x".format(it) }
