buildscript { // Add the buildscript block for classpath dependencies
    repositories {
        google()
        mavenCentral()
    }
}

allprojects {
    repositories {
        google()
        mavenCentral()
    }
    // No dependencies block needed here for the google-services plugin
}

val newBuildDir: Directory =
    rootProject.layout.buildDirectory
        .dir("../../build")
        .get()
rootProject.layout.buildDirectory.value(newBuildDir)

subprojects {
    val newSubprojectBuildDir: Directory = newBuildDir.dir(project.name)
    project.layout.buildDirectory.value(newSubprojectBuildDir)
    
    // The google-services plugin will need to be applied in the specific
    // module's build.gradle.kts file (e.g., app/build.gradle.kts) 
    // using: plugins { id("com.google.gms.google-services") }
}
// Remove the problematic subprojects evaluationDependsOn block
/*
subprojects {
    project.evaluationDependsOn(":app") 
}
*/

tasks.register<Delete>("clean") {
    delete(rootProject.layout.buildDirectory)
}

