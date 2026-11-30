package de.plexiglasog.plexis_smartphones.data

import com.mojang.serialization.Codec
import de.plexiglasog.plexis_smartphones.PlexisSmartphones
import de.plexiglasog.plexis_smartphones.PlexisSmartphones.LOGGER
import de.plexiglasog.plexis_smartphones.PlexisSmartphones.MOD_ID
import de.plexiglasog.plexis_smartphones.util.phone.PhoneProfile
import net.minecraft.core.Registry
import net.minecraft.core.component.DataComponentType
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.network.codec.ByteBufCodecs

object PlexisSmartphonesDataComponents {

    @JvmStatic
    val PHONE_PROFILE = Registry.register(
        BuiltInRegistries.DATA_COMPONENT_TYPE,
        PlexisSmartphones.id("phone_profile"),
        DataComponentType.builder<PhoneProfile>()
            .persistent(PhoneProfile.CODEC)
            .networkSynchronized(PhoneProfile.STREAM_CODEC)
            .build()
    )

    @JvmStatic
    val PHONE_ON_OFF = Registry.register(
        BuiltInRegistries.DATA_COMPONENT_TYPE,
        PlexisSmartphones.id("phone_on_off_status"),
        DataComponentType.builder<Boolean>()
            .persistent(Codec.BOOL)
            .networkSynchronized(ByteBufCodecs.BOOL)
            .build()
    )

    @JvmStatic
    val LAST_CHARGE_DRAIN_TICK = Registry.register(
        BuiltInRegistries.DATA_COMPONENT_TYPE,
        PlexisSmartphones.id("phone_last_charge_drain_tick"),
        DataComponentType.builder<Long>()
            .persistent(Codec.LONG)
            .networkSynchronized(ByteBufCodecs.LONG)
            .build()
    )

    val PHONE_TURNED_OFF_TICK = Registry.register(
        BuiltInRegistries.DATA_COMPONENT_TYPE,
        PlexisSmartphones.id("phone_turned_off_tick"),
        DataComponentType.builder<Long>()
            .persistent(Codec.LONG)
            .networkSynchronized(ByteBufCodecs.LONG)
            .build()
    )

    @JvmStatic
    val PHONE_OUT_OF_CHARGE = Registry.register(
        BuiltInRegistries.DATA_COMPONENT_TYPE,
        PlexisSmartphones.id("phone_out_of_charge"),
        DataComponentType.builder<Boolean>()
            .persistent(Codec.BOOL)
            .networkSynchronized(ByteBufCodecs.BOOL)
            .build()
    )

    @JvmStatic
    val CHARGE_DURATION_TICK = Registry.register(
        BuiltInRegistries.DATA_COMPONENT_TYPE,
        PlexisSmartphones.id("phone_charge_duration_per_tick"),
        DataComponentType.builder<Int>()
            .persistent(Codec.INT)
            .networkSynchronized(ByteBufCodecs.INT)
            .build()
    )

    fun registerDataComponents() {
        LOGGER.info("Registering Data Components for $MOD_ID")
    }
}