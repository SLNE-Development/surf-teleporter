import dev.slne.surf.api.gradle.util.registerRequired

plugins {
    id("dev.slne.surf.api.gradle.paper-plugin")
}

surfPaperPluginApi {
    mainClass("dev.slne.surf.teleporter.PaperMain")
    authors.addAll("Jo_field", "Ammo")

    serverDependencies {
        // Renders every text in each player's language (i18n/teleporter)
        registerRequired("surf-core-paper")
    }
}

paper {
    name = "surf-teleporter" // No data loss after module split
}

dependencies {
    api(projects.surfTeleporterCoreClient)
    compileOnly(libs.surf.core.api.paper)
}
