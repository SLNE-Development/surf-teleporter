package dev.slne.surf.teleporter.core.client.dialog

import dev.slne.surf.api.core.messages.adventure.appendNewline
import dev.slne.surf.api.core.messages.adventure.buildText
import dev.slne.surf.api.core.messages.builder.SurfComponentBuilder
import dev.slne.surf.teleporter.core.client.appendBullet
import dev.slne.surf.teleporter.core.client.i18n.TeleporterTranslations
import dev.slne.surf.teleporter.core.client.teleporter.Teleporter
import dev.slne.surf.teleporter.core.client.teleporter.field.TeleporterFieldParseResult
import net.kyori.adventure.text.Component

/**
 * Every piece of text the teleporter dialogs are built from, in the language of the player the
 * dialog is built for.
 *
 * Dialogs themselves are platform specific, their wording is not.
 *
 * @param language the language the texts are rendered in
 */
class TeleporterDialogTexts(private val language: String) {

    /**
     * The labels and tooltips of the buttons, in the same language.
     */
    val buttons = TeleporterButtonTexts(language)

    /**
     * The title every teleporter dialog carries.
     */
    val dialogTitle: Component get() = text("title")

    /**
     * The header of the dialog creating a teleporter.
     */
    val createHeader: Component get() = text("create.header")

    /**
     * The header of the dialog configuring a teleporter.
     */
    val editHeader: Component get() = text("edit.header")

    /**
     * The body shown when no teleporter exists yet.
     */
    val emptyListBody: Component get() = text("list.empty")

    /**
     * The body of the teleporter management dialog.
     *
     * @param teleporterCount how many teleporters currently exist
     * @return the body text
     */
    fun mainBody(teleporterCount: Int): Component = buildText {
        append(text("main.body", "count" to teleporterCount))
        appendNewline(2)
    }

    /**
     * The body of the dialog listing every teleporter.
     *
     * @param teleporterCount how many teleporters currently exist
     * @return the body text
     */
    fun listBody(teleporterCount: Int): Component = text("list.body", "count" to teleporterCount)

    /**
     * The body of the dialogs creating and configuring a teleporter.
     *
     * @param header the header telling the player what they are doing
     * @param worldNames the names of every world a teleporter can be configured for
     * @param teleporter the teleporter being created or configured
     * @return the body text
     */
    fun configureBody(
        header: Component,
        worldNames: Collection<String>,
        teleporter: Teleporter
    ): Component = buildText {
        append(header)
        appendNewline(2)

        append(text("configure.worlds"))
        appendNewline()
        worldNames.forEachIndexed { index, worldName ->
            appendBullet()
            variableValue(worldName)

            if (index < worldNames.size - 1) {
                appendNewline()
            }
        }

        appendNewline(2)
        appendTeleporterInformation(teleporter)
    }

    /**
     * The title of the dialog describing a single teleporter.
     *
     * @param teleporter the teleporter being described
     * @return the title text
     */
    fun infoTitle(teleporter: Teleporter): Component = buildText {
        append(dialogTitle)
        appendSpace()
        variableValue(teleporter.name)
    }

    /**
     * The body of the dialog describing a single teleporter.
     *
     * @param teleporter the teleporter being described
     * @return the body text
     */
    fun infoBody(teleporter: Teleporter): Component = buildText {
        append(text("info.header"))
        appendNewline(2)

        appendTeleporterInformation(teleporter)
    }

    /**
     * The body of the dialog deleting a teleporter.
     *
     * @param teleporter the teleporter being deleted
     * @return the body text
     */
    fun deleteBody(teleporter: Teleporter): Component = buildText {
        append(text("delete.header"))
        appendNewline(2)

        appendTeleporterInformation(teleporter)
    }

    /**
     * The body of the dialog reporting values that could not be read.
     *
     * @param invalidFields the fields that could not be read
     * @return the body text
     */
    fun errorBody(invalidFields: Collection<TeleporterFieldParseResult>): Component = buildText {
        append(text("error.header"))
        appendNewline(2)

        appendCollectionNewLine(
            collection = invalidFields,
            linePrefix = Component.empty()
        ) { field ->
            field.message(language)
        }

        appendNewline(2)
        append(text("error.retry"))
    }

    /**
     * The body of the dialog reporting a finished action.
     *
     * @param type the action that was carried out
     * @param teleporter the teleporter the action was carried out on, if it still exists
     * @return the body text
     */
    fun successBody(type: TeleporterActionType, teleporter: Teleporter?): Component = buildText {
        append(text("success.header"))
        appendNewline(2)

        append(
            text(
                when (type) {
                    TeleporterActionType.CREATE -> "success.created"
                    TeleporterActionType.EDIT -> "success.edited"
                    TeleporterActionType.DELETE -> "success.deleted"
                }
            )
        )
        appendNewline(2)

        if (type != TeleporterActionType.DELETE && teleporter != null) {
            appendBullet()
            primary("UUID: ")
            variableValue(teleporter.uuid.toString())
        }
    }

    private fun SurfComponentBuilder.appendTeleporterInformation(teleporter: Teleporter) {
        append(text("values"))
        appendNewline(2)

        appendBullet()
        teleporter.teleporterNameField.appendInfo(this, language)
        appendNewline(2)

        appendBullet()
        primary("UUID:")
        appendSpace()
        variableValue(teleporter.uuid.toString())
        appendNewline(2)

        appendBullet()
        teleporter.originLocationField.appendInfo(this, language)
        appendNewline(2)

        appendBullet()
        teleporter.targetLocationField.appendInfo(this, language)
        appendNewline(2)

        appendBullet()
        teleporter.boxField.appendInfo(this, language)
    }

    private fun text(name: String, vararg placeholders: Pair<String, Any?>) =
        TeleporterTranslations.translate(
            language,
            "${TeleporterTranslations.NAMESPACE}.dialog.$name",
            *placeholders
        )

    companion object {
        /**
         * The width every teleporter dialog renders its body with.
         */
        const val BODY_WIDTH = 400

        /**
         * The number of columns the dialog describing a teleporter renders its buttons in.
         */
        const val INFO_COLUMNS = 1

        /**
         * The number of columns the dialog listing every teleporter renders its entries in.
         */
        const val LIST_COLUMNS = 1

        /**
         * The width of a single entry in the dialog listing every teleporter.
         */
        const val LIST_BUTTON_WIDTH = 400
    }
}
