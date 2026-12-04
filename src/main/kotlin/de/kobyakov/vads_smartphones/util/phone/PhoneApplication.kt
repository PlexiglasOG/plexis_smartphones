package de.kobyakov.vads_smartphones.util.phone

import com.mojang.serialization.Codec
import de.kobyakov.vads_smartphones.util.VadsSmartphonesRegistries.PHONE_APPLICATION_REGISTRY
import de.kobyakov.vads_smartphones.util.VadsSmartphonesRegistries.PHONE_APPLICATION_REGISTRY_KEY
import net.minecraft.network.RegistryFriendlyByteBuf
import net.minecraft.network.codec.ByteBufCodecs
import net.minecraft.network.codec.StreamCodec

/**
 * Interface used as a standard to make working with Apps easier
 */
interface PhoneApplication {

    companion object {
        val CODEC: Codec<PhoneApplication> = PHONE_APPLICATION_REGISTRY.byNameCodec()

        val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, PhoneApplication> =
            ByteBufCodecs.registry(PHONE_APPLICATION_REGISTRY_KEY)
    }
}