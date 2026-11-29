package de.plexiglasog.plexis_smartphones.data

import de.plexiglasog.plexis_smartphones.PlexisSmartphones
import de.plexiglasog.plexis_smartphones.PlexisSmartphones.LOGGER
import de.plexiglasog.plexis_smartphones.PlexisSmartphones.MOD_ID
import de.plexiglasog.plexis_smartphones.util.phone.PhoneProfile
import net.minecraft.core.Registry
import net.minecraft.core.component.DataComponentType
import net.minecraft.core.registries.BuiltInRegistries

object PlexisSmartphonesDataComponents {

    @JvmStatic
    val PHONE_PROFILE = Registry.register(
        BuiltInRegistries.DATA_COMPONENT_TYPE,
        PlexisSmartphones.id("phone_profile"),
        DataComponentType.builder<PhoneProfile>().persistent(PhoneProfile.CODEC)
            .networkSynchronized(PhoneProfile.STREAM_CODEC)
            .build()
    )

    fun registerDataComponents() {
        LOGGER.info("Registering Data Components for $MOD_ID")
    }
}