package de.kobyakov.vads_smartphones.data

import com.mojang.serialization.Codec
import de.kobyakov.vads_smartphones.VadsSmartphones
import de.kobyakov.vads_smartphones.VadsSmartphones.LOGGER
import de.kobyakov.vads_smartphones.VadsSmartphones.MOD_ID
import de.kobyakov.vads_smartphones.util.phone.PhoneProfile
import net.minecraft.core.Registry
import net.minecraft.core.component.DataComponentType
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.network.codec.ByteBufCodecs

object VadsSmartphonesDataComponents {

    @JvmStatic
    val PHONE_PROFILE = Registry.register(
        BuiltInRegistries.DATA_COMPONENT_TYPE,
        VadsSmartphones.id("phone_profile"),
        DataComponentType.builder<PhoneProfile>()
            .persistent(PhoneProfile.CODEC)
            .networkSynchronized(PhoneProfile.STREAM_CODEC)
            .build()
    )

    @JvmStatic
    val PHONE_ON_OFF = Registry.register(
        BuiltInRegistries.DATA_COMPONENT_TYPE,
        VadsSmartphones.id("phone_on_off_status"),
        DataComponentType.builder<Boolean>()
            .persistent(Codec.BOOL)
            .networkSynchronized(ByteBufCodecs.BOOL)
            .build()
    )

    @JvmStatic
    val LAST_CHARGE_DRAIN_TICK = Registry.register(
        BuiltInRegistries.DATA_COMPONENT_TYPE,
        VadsSmartphones.id("phone_last_charge_drain_tick"),
        DataComponentType.builder<Long>()
            .persistent(Codec.LONG)
            .networkSynchronized(ByteBufCodecs.LONG)
            .build()
    )

    val PHONE_TURNED_OFF_TICK = Registry.register(
        BuiltInRegistries.DATA_COMPONENT_TYPE,
        VadsSmartphones.id("phone_turned_off_tick"),
        DataComponentType.builder<Long>()
            .persistent(Codec.LONG)
            .networkSynchronized(ByteBufCodecs.LONG)
            .build()
    )

    @JvmStatic
    val PHONE_OUT_OF_CHARGE = Registry.register(
        BuiltInRegistries.DATA_COMPONENT_TYPE,
        VadsSmartphones.id("phone_out_of_charge"),
        DataComponentType.builder<Boolean>()
            .persistent(Codec.BOOL)
            .networkSynchronized(ByteBufCodecs.BOOL)
            .build()
    )

    @JvmStatic
    val CHARGE_DURATION_TICK = Registry.register(
        BuiltInRegistries.DATA_COMPONENT_TYPE,
        VadsSmartphones.id("phone_charge_duration_per_tick"),
        DataComponentType.builder<Int>()
            .persistent(Codec.INT)
            .networkSynchronized(ByteBufCodecs.INT)
            .build()
    )

    fun registerDataComponents() {
        LOGGER.info("Registering Data Components for $MOD_ID")
    }
}