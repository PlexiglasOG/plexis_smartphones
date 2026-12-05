package de.kobyakov.vads_smartphones.client

import de.kobyakov.vads_smartphones.VadsSmartphones.LOGGER
import de.kobyakov.vads_smartphones.VadsSmartphones.MOD_ID
import de.kobyakov.vads_smartphones.client.gui.registerMenuTypes
import de.kobyakov.vads_smartphones.client.keybind.initializeKeyinds
import de.kobyakov.vads_smartphones.client.registry.VadsSmartphonesClientPhoneApplicationRegistry
import de.kobyakov.vads_smartphones.data.VadsSmartphonesDataComponents
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.TextColor


object VadsSmartphonesClient : ClientModInitializer {

    private fun registerTooltips() {
        ItemTooltipCallback.EVENT.register { stack, context, flag, components ->
            val outOfCharge = stack.get(VadsSmartphonesDataComponents.PHONE_OUT_OF_CHARGE)
            if ((outOfCharge != null) && outOfCharge) {
                components.add(
                    Component.translatable("tooltip.$MOD_ID.out_of_charge").withColor(TextColor.DARK_RED)
                )
            }
        }



        LOGGER.info("Registering Tooltips for $MOD_ID")
    }

    override fun onInitializeClient() {
        // This entrypoint is suitable for setting up client-specific logic, such as rendering.
        initializeKeyinds()
        registerMenuTypes()
        registerTooltips()
        VadsSmartphonesClientPhoneApplicationRegistry.initialize()
    }
}