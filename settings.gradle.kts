rootProject.name = "windows-kotlin"

include("metadata", "bindgen", "windows-runtime", "windows")
project(":windows-runtime").projectDir = file("runtime")
for (line in file("windows/modules.txt").readLines()) {
    val name = line.substringBefore('\t')
    include(name)
    project(":$name").projectDir = file("windows/$name")
}

dependencyResolutionManagement {
    repositories {
        mavenCentral()
        exclusiveContent {
            forRepository {
                ivy("https://api.nuget.org/v3-flatcontainer") {
                    patternLayout {
                        artifact("[module]/[revision]/[module].[revision].[ext]")
                    }
                    metadataSources {
                        artifact()
                    }
                }
            }
            filter {
                includeGroup("nuget")
            }
        }
    }
}
