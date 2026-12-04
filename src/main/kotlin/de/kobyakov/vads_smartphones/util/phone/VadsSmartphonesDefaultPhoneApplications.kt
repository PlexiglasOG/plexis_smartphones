package de.kobyakov.vads_smartphones.util.phone

import de.kobyakov.vads_smartphones.VadsSmartphones
import de.kobyakov.vads_smartphones.VadsSmartphones.LOGGER
import de.kobyakov.vads_smartphones.VadsSmartphones.MOD_ID
import de.kobyakov.vads_smartphones.util.VadsSmartphonesRegistries.PHONE_APPLICATION_REGISTRY
import net.minecraft.core.Registry

object VadsSmartphonesDefaultPhoneApplications {

    val HOME_SCREEN = Registry.register(
        PHONE_APPLICATION_REGISTRY,
        VadsSmartphones.id("home_screen"),
        DefaultPhoneApplication()
    )


    fun initialize() {
        LOGGER.info("Registering Default Phone Applications for $MOD_ID")
    }

    // Marker class, just for implementation. Maybe extended further on
    class DefaultPhoneApplication : PhoneApplication {
        internal constructor()
    }
}