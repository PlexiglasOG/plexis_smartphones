package de.kobyakov.vads_smartphones.util

import de.kobyakov.vads_smartphones.VadsSmartphones
import de.kobyakov.vads_smartphones.VadsSmartphones.LOGGER
import de.kobyakov.vads_smartphones.VadsSmartphones.MOD_ID
import de.kobyakov.vads_smartphones.util.phone.PhoneApplication
import net.fabricmc.fabric.api.event.registry.FabricRegistryBuilder
import net.fabricmc.fabric.api.event.registry.RegistryAttribute
import net.minecraft.core.Registry
import net.minecraft.resources.ResourceKey

object VadsSmartphonesRegistries {

    val PHONE_APPLICATION_REGISTRY_KEY =
        ResourceKey.createRegistryKey<PhoneApplication>(VadsSmartphones.id("phone_application_registry"))

    val PHONE_APPLICATION_REGISTRY: Registry<PhoneApplication> = FabricRegistryBuilder
        .create(PHONE_APPLICATION_REGISTRY_KEY)
        .attribute(RegistryAttribute.SYNCED)
        .buildAndRegister()

    fun initializeModRegistries() {
        LOGGER.info("Initializing registries for $MOD_ID")
    }
}