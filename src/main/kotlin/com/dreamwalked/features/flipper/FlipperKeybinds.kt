package com.dreamwalked.features.flipper

import com.mojang.blaze3d.platform.InputConstants
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper
import net.minecraft.client.KeyMapping
import net.minecraft.resources.Identifier

object FlipperKeybinds {
    private val category = KeyMapping.Category.register(
        Identifier.fromNamespaceAndPath("cosine-addons-modern", "flipper")
    )

    private val toggleAutoOpen = register("toggle_auto_open")
    private val toggleAutoBuy = register("toggle_auto_buy")
    private val openAuctionHouse = register("open_auction_house")
    private val openBazaar = register("open_bazaar")

    fun init() {
        ClientTickEvents.END_CLIENT_TICK.register { client ->
            while (toggleAutoOpen.consumeClick()) {
                FlipperService.setAutoOpen(!FlipperConfig.autoOpen)
            }
            while (toggleAutoBuy.consumeClick()) {
                FlipperService.setAutoBuy(!FlipperConfig.autoBuy)
            }
            while (openAuctionHouse.consumeClick()) {
                client.player?.connection?.sendCommand("ah")
            }
            while (openBazaar.consumeClick()) {
                client.player?.connection?.sendCommand("bz")
            }
        }
    }

    private fun register(name: String): KeyMapping = KeyMappingHelper.registerKeyMapping(
        KeyMapping(
            "key.cosine-addons-modern.$name",
            InputConstants.Type.KEYBOARD,
            InputConstants.UNKNOWN.value,
            category
        )
    )
}
