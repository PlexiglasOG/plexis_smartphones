package de.plexiglasog.plexis_smartphones.util.phone

import com.mojang.serialization.Codec
import com.mojang.serialization.codecs.RecordCodecBuilder
import io.netty.buffer.ByteBuf
import net.minecraft.core.UUIDUtil
import net.minecraft.network.codec.StreamCodec
import java.util.*


data class PhoneProfile(
    val profileId: UUID
) {
    //No Args Constructor kept private. Is used for the empty() funcitonality. Use the NIL-UUID
    private constructor() : this(UUID.fromString("00000000-0000-0000-0000-000000000000"))

    companion object {
        // Empty Profile for "null" cases
        @JvmStatic
        fun empty() = PhoneProfile()

        @JvmStatic
        fun random() = PhoneProfile(UUID.randomUUID())

        @JvmStatic
        val STREAM_CODEC: StreamCodec<ByteBuf, PhoneProfile> = StreamCodec.composite(
            UUIDUtil.STREAM_CODEC, PhoneProfile::profileId, ::PhoneProfile
        )

        @JvmStatic
        val CODEC: Codec<PhoneProfile> = RecordCodecBuilder.create {
            it.group(
                UUIDUtil.CODEC.fieldOf("profile_id").forGetter(PhoneProfile::profileId)
            ).apply(it, ::PhoneProfile)
        }

    }
}