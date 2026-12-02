package dev.slne.surf.teleporter.minestom.listener

import dev.slne.surf.api.minestom.coroutine.minestomScope
import dev.slne.surf.api.minestom.event.EventRegistrar
import dev.slne.surf.api.minestom.extension.addListener
import dev.slne.surf.api.minestom.permission.hasPermission
import dev.slne.surf.teleporter.core.client.i18n.TeleporterTranslations
import dev.slne.surf.teleporter.core.client.message.TeleporterMessages
import dev.slne.surf.teleporter.core.client.permission.TeleporterPermissions
import dev.slne.surf.teleporter.core.client.sound.playTeleportSound
import dev.slne.surf.teleporter.core.client.teleporter.TeleporterCooldownService
import dev.slne.surf.teleporter.core.client.teleporter.TeleporterService
import dev.slne.surf.teleporter.minestom.dialog.crud.view.TeleporterInfoDialog
import dev.slne.surf.teleporter.minestom.teleporter.moveTo
import dev.slne.surf.teleporter.minestom.teleporter.toTeleporterPosition
import kotlinx.coroutines.future.await
import kotlinx.coroutines.launch
import net.minestom.server.coordinate.Point
import net.minestom.server.entity.GameMode
import net.minestom.server.event.Event
import net.minestom.server.event.EventNode
import net.minestom.server.event.player.PlayerBlockInteractEvent
import net.minestom.server.event.player.PlayerMoveEvent

/**
 * Handles everything players do to teleporters: stepping onto them and touching them.
 */
object TeleporterListener : EventRegistrar {

    override fun register(node: EventNode<Event>) {
        node.addListener(::onPlayerMove)
        node.addListener(::onBlockInteract)
    }

    private fun onPlayerMove(event: PlayerMoveEvent) {
        val player = event.player
        if (!hasChangedBlock(player.position, event.newPosition)) return

        if (player.gameMode == GameMode.SPECTATOR) return
        if (TeleporterService.teleporterCount == 0) return

        val instance = player.instance ?: return
        val position = event.newPosition.toTeleporterPosition(instance) ?: return
        val teleporter = TeleporterService.getTeleporterAt(position) ?: return

        val playerUuid = player.uuid
        val use = TeleporterCooldownService.startUse(playerUuid) ?: return

        val move = player.moveTo(teleporter.targetLocation)
        if (move == null) {
            TeleporterCooldownService.cancelUse(playerUuid, use)
            return
        }

        minestomScope.launch {
            try {
                move.await()
                TeleporterCooldownService.finishUse(playerUuid, use)
                player.playTeleportSound()
            } catch (throwable: Throwable) {
                TeleporterCooldownService.cancelUse(playerUuid, use)
                throw throwable
            }
        }
    }

    private fun onBlockInteract(event: PlayerBlockInteractEvent) {
        val player = event.player

        if (!player.hasPermission(TeleporterPermissions.COMMAND_TELEPORTER_GENERIC)) {
            return
        }

        val position = event.blockPosition.toTeleporterPosition(event.instance) ?: return

        val padAtBlock = TeleporterService.getTeleporterAt(position)
        val padAbove = TeleporterService.getTeleporterAt(position.add(0.0, 1.0, 0.0))

        val porter = padAtBlock ?: padAbove ?: return

        val language = TeleporterTranslations.language(player)
        player.sendMessage(
            TeleporterMessages.teleporterAtBlock(language) {
                TeleporterInfoDialog.createDialog(language, porter)
            }
        )

        event.isCancelled = true
    }

    private fun hasChangedBlock(from: Point, to: Point) =
        from.blockX() != to.blockX() || from.blockY() != to.blockY() || from.blockZ() != to.blockZ()
}
