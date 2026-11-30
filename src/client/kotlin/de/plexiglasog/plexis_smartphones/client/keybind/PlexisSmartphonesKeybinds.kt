package de.plexiglasog.plexis_smartphones.client.keybind

import com.mojang.blaze3d.platform.InputConstants
import de.plexiglasog.plexis_smartphones.PlexisSmartphones
import de.plexiglasog.plexis_smartphones.PlexisSmartphones.LOGGER
import de.plexiglasog.plexis_smartphones.PlexisSmartphones.MOD_ID
import de.plexiglasog.plexis_smartphones.client.gui.phone.PhoneScreen
import de.plexiglasog.plexis_smartphones.data.PlexisSmartphonesDataComponents
import de.plexiglasog.plexis_smartphones.items.DEBUG_PHONE
import de.plexiglasog.plexis_smartphones.items.phone.PhoneItem
import de.plexiglasog.plexis_smartphones.items.phone.isPhoneOn
import de.plexiglasog.plexis_smartphones.util.phone.PhoneProfile
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents
import net.minecraft.client.KeyMapping
import net.minecraft.core.component.DataComponents
import net.minecraft.network.chat.Component
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.component.DyedItemColor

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

val DEBUG_SWITCH_POWER_PHONE = KeyMappingHelper.registerKeyMapping(
    KeyMapping(
        "key.$MOD_ID.switch_phone_status",
        InputConstants.Type.KEYBOARD,
        InputConstants.KEY_O,
        PLEXIS_SMARTPHONES_KEYBIND_CATEGORY
    )
)

private var closedDebugGuiThisTick = false;
private var poweredPhoneThisTick = false;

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
            if (it.gui.screen() != null) continue

            val debugPhoneScreenItemStack = ItemStack(DEBUG_PHONE)
            debugPhoneScreenItemStack[PlexisSmartphonesDataComponents.PHONE_PROFILE] = PhoneProfile.empty()
            debugPhoneScreenItemStack[DataComponents.DYED_COLOR] = DyedItemColor(0xE20074)

            it.gui.setScreen(
                PhoneScreen(
                    debugPhoneScreenItemStack,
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
    ScreenEvents.BEFORE_INIT.register { minecraft, screen, i, i1 ->
        if (screen !is PhoneScreen) return@register

        ScreenKeyboardEvents.afterKeyPress(screen).register { screen, event ->
            if (!DEBUG_SWITCH_POWER_PHONE.matches(event)) return@register

            val itemStack = (minecraft.gui.screen() as PhoneScreen).phoneItemStack
            itemStack.isPhoneOn()?.let { phoneOn ->
                if (phoneOn) {
                    PhoneItem.turnOff(itemStack, minecraft.level!!)
                } else {
                    PhoneItem.turnOn(itemStack, minecraft.level!!)
                }
            }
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