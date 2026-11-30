package de.plexiglasog.plexis_smartphones.client

import de.plexiglasog.plexis_smartphones.PlexisSmartphones.LOGGER
import de.plexiglasog.plexis_smartphones.PlexisSmartphones.MOD_ID
import de.plexiglasog.plexis_smartphones.client.gui.registerMenuTypes
import de.plexiglasog.plexis_smartphones.client.keybind.initializeKeyinds
import de.plexiglasog.plexis_smartphones.data.PlexisSmartphonesDataComponents
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.TextColor


object PlexisSmartphonesClient : ClientModInitializer {

    private fun registerTooltips() {
        ItemTooltipCallback.EVENT.register { stack, context, flag, components ->
            val outOfCharge = stack.get(PlexisSmartphonesDataComponents.PHONE_OUT_OF_CHARGE)
            if ((outOfCharge != null) && outOfCharge) {
                components.add(
                    Component.translatable("tooltip.plexis_smartphones.out_of_charge").withColor(TextColor.DARK_RED)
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
    }
}