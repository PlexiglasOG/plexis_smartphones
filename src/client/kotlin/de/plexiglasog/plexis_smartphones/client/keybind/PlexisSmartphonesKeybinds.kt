package de.plexiglasog.plexis_smartphones.client.keybind

import com.mojang.blaze3d.platform.InputConstants
import de.plexiglasog.plexis_smartphones.PlexisSmartphones
import de.plexiglasog.plexis_smartphones.PlexisSmartphones.LOGGER
import de.plexiglasog.plexis_smartphones.PlexisSmartphones.MOD_ID
import de.plexiglasog.plexis_smartphones.client.gui.phone.PhoneMenu
import de.plexiglasog.plexis_smartphones.client.gui.phone.PhoneScreen
import de.plexiglasog.plexis_smartphones.client.util.phone.ClientPhoneProfile
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents
import net.minecraft.client.KeyMapping
import net.minecraft.network.chat.Component

// Keybind Category to sort it nicely
val PLEXIS_SMARTPHONES_KEYBIND_CATEGORY: KeyMapping.Category = KeyMapping.Category.register(
    PlexisSmartphones.id("plexis_smartphones_keybind_category")
)

//Keybinds
val DEBUG_GUI_KEYBIND = KeyMappingHelper.registerKeyMapping(
    KeyMapping(
        "key.$MOD_ID.debug_phone",
        InputConstants.Type.KEYBOARD,
        InputConstants.KEY_P,
        PLEXIS_SMARTPHONES_KEYBIND_CATEGORY
    )
)
private var closedDebugGuiThisTick = false;

// Register different KeyBind events
private fun registerClientTickEvents() {
    // Opening DEBUG_GUI Event
    ClientTickEvents.END_CLIENT_TICK.register {
        if (closedDebugGuiThisTick) {
            closedDebugGuiThisTick = false
            while (DEBUG_GUI_KEYBIND.consumeClick()) {
                // Drain buffered clicks
            }
            return@register
        }
        // If we can open GUI
        while (DEBUG_GUI_KEYBIND.consumeClick()) {
            val player = it.player ?: continue

            if (it.gui.screen() != null) continue

            it.gui.setScreen(
                PhoneScreen(
                    PhoneMenu(
                        0,
                        player.inventory,
                        ClientPhoneProfile.empty()
                    ),
                    player.inventory,
                    Component.empty()
                )
            )
        }
    }

    LOGGER.info("Registered ClientTickEvents for $MOD_ID")
}

private fun registerScreenEvents() {
    ScreenEvents.BEFORE_INIT.register { minecraft, screen, i, i1 ->
        if (screen !is PhoneScreen) return@register
        // If we are in a PhoneScreen, we need to close it
        ScreenKeyboardEvents.afterKeyPress(screen).register { screen, event ->
            if (!DEBUG_GUI_KEYBIND.matches(event)) return@register
            // Pop the screen, we want to close it
            closedDebugGuiThisTick = true
            minecraft.gui.setScreen(null)
        }
    }

    LOGGER.info("Registered ScreenEvents for $MOD_ID")
}

fun initializeKeyinds() {
    registerClientTickEvents()
    registerScreenEvents()

    // Notify Log that we are done
    LOGGER.info("Initialized Keybinds for $MOD_ID")
}