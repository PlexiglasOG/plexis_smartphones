package de.plexiglasog.plexis_smartphones.client.gui

import de.plexiglasog.plexis_smartphones.PlexisSmartphones
import de.plexiglasog.plexis_smartphones.PlexisSmartphones.LOGGER
import de.plexiglasog.plexis_smartphones.PlexisSmartphones.MOD_ID
import de.plexiglasog.plexis_smartphones.client.gui.phone.PhoneMenu
import de.plexiglasog.plexis_smartphones.client.util.phone.ClientPhoneProfile
import net.fabricmc.fabric.api.menu.v1.ExtendedMenuType
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.world.inventory.MenuType

val PHONE_MENU: MenuType<PhoneMenu> = Registry.register(
    BuiltInRegistries.MENU,
    PlexisSmartphones.id("phone_gui_menu"),
    ExtendedMenuType(::PhoneMenu, ClientPhoneProfile.STREAM_CODEC)
)

fun registerMenuTypes() {
    LOGGER.info("Registering Menu Types for $MOD_ID")
}