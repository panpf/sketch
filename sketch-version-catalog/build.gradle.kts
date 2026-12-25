plugins {
    `version-catalog`
}

catalog {
    versionCatalog {
        val version = property("versionName").toString()
        val group = property("GROUP").toString()

        val versionAlias = version("sketch", version)

        rootProject.subprojects
            .filter { subproject ->
                subproject.name in publicModules
            }
            .forEach { subproject ->
                library(
                    subproject.name.substringAfter("sketch-"),
                    group,
                    subproject.name
                ).versionRef(versionAlias)
            }
    }
}
