package dev.slne.surf.teleporter.core.client.i18n

import dev.slne.surf.api.core.util.logger
import dev.slne.surf.core.api.i18n.SurfTranslationsApi
import dev.slne.surf.core.api.i18n.TranslationRegistration
import net.kyori.adventure.audience.Audience
import net.kyori.adventure.text.Component

/**
 * The texts of the teleporters (`i18n/teleporter/<language>.yml`), rendered by surf-core in each
 * player's language.
 */
object TeleporterTranslations {
    const val NAMESPACE = "teleporter"

    private val log = logger()

    /**
     * Registers the texts with surf-core; called once while the plugin loads.
     *
     * @param classLoader the class loader of the plugin, which holds the text files
     */
    fun register(classLoader: ClassLoader) {
        when (val result = SurfTranslationsApi.registerTranslations(NAMESPACE, classLoader)) {
            is TranslationRegistration.Registered ->
                result.warnings.forEach { log.atWarning().log("Translation problem: %s", it) }

            else -> log.atSevere().log("Translations of %s not registered: %s", NAMESPACE, result)
        }
    }

    /**
     * The language texts are rendered in for [audience]; German for the console.
     *
     * @param audience the receiver of the texts
     * @return the language, e.g. `de` or `en`
     */
    fun language(audience: Audience): String = SurfTranslationsApi.language(audience)

    /**
     * Renders the text [key] in [language].
     *
     * @param language the language to render in
     * @param key the full key of the text
     * @param placeholders the values of the text's placeholders
     * @return the rendered text
     */
    fun translate(language: String, key: String, vararg placeholders: Pair<String, Any?>): Component =
        SurfTranslationsApi.translate(language, key, *placeholders)
}
