plugins {
    `java-platform`
}

dependencies {
    constraints {
        rootProject.subprojects
            .filter { subproject ->
                subproject.name in publicModules
            }
            .forEach { subproject ->
                api(project(subproject.path))
            }
    }
}
