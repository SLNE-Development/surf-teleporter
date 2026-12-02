@file:Suppress("UnstableApiUsage")

package dev.slne.surf.teleporter.dialogs

import dev.slne.surf.api.paper.dialog.builder.DialogBaseBuilder
import dev.slne.surf.teleporter.core.client.dialog.TeleporterInputTexts
import dev.slne.surf.teleporter.core.client.teleporter.field.TeleporterField

/**
 * Adds the input field this teleporter field is typed in to [baseBuilder].
 *
 * @param baseBuilder the dialog the field is shown in
 * @param language the language of the player the dialog is built for
 */
fun TeleporterField<*>.buildInputField(baseBuilder: DialogBaseBuilder, language: String) =
    baseBuilder.input {
        text(fieldName) {
            label(displayName(language))
            maxLength(TeleporterInputTexts.INPUT_MAX_LENGTH)
            width(TeleporterInputTexts.INPUT_WIDTH)

            initial(asString())
        }
    }
