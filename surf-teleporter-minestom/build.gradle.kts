import dev.slne.surf.api.gradle.util.slneReleases

plugins {
    id("dev.slne.surf.api.gradle.minestom")
}

minestomPluginFile {
    main = "dev.slne.surf.teleporter.minestom.SurfTeleporterMinestomPlugin"
    authors = listOf("Jo_field", "Ammo", "twisti")

    pluginDependencies {
        // Renders every text in each player's language (i18n/teleporter)
        register("surf-core-minestom")
    }
}

dependencies {
    api(projects.surfTeleporterCoreClient)
    compileOnly(libs.surf.core.api.minestom)
}

publishing {
    repositories {
        slneReleases()
    }
}
