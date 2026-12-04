package de.kobyakov.vads_smartphones.util.phone

import com.mojang.serialization.Codec
import com.mojang.serialization.codecs.RecordCodecBuilder
import net.minecraft.core.UUIDUtil
import net.minecraft.network.codec.StreamCodec
import java.util.*


data class PhoneProfile(
    val profileId: UUID,
    var currentApplication: PhoneApplication
) {
    //No Args Constructor kept private. Is used for the empty() funcitonality. Use the NIL-UUID
    private constructor() : this(
        UUID.fromString("00000000-0000-0000-0000-000000000000"),
        VadsSmartphonesDefaultPhoneApplications.HOME_SCREEN
    )

    companion object {
        // Empty Profile for "null" cases
        @JvmStatic
        fun empty() = PhoneProfile()

        @JvmStatic
        fun random() = PhoneProfile(UUID.randomUUID(), VadsSmartphonesDefaultPhoneApplications.HOME_SCREEN)

        @JvmStatic
        val STREAM_CODEC = StreamCodec.composite(
            UUIDUtil.STREAM_CODEC,
            PhoneProfile::profileId,
            PhoneApplication.STREAM_CODEC,
            PhoneProfile::currentApplication,
            ::PhoneProfile
        )

        @JvmStatic
        val CODEC: Codec<PhoneProfile> = RecordCodecBuilder.create {
            it.group(
                UUIDUtil.CODEC.fieldOf("profile_id").forGetter(PhoneProfile::profileId),
                PhoneApplication.CODEC.fieldOf("current_application").forGetter(PhoneProfile::currentApplication)
            ).apply(it, ::PhoneProfile)
        }

    }
}