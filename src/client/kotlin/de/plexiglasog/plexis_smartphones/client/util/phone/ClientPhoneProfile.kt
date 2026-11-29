package de.plexiglasog.plexis_smartphones.client.util.phone

import io.netty.buffer.ByteBuf
import net.minecraft.core.UUIDUtil
import net.minecraft.network.codec.StreamCodec
import java.util.*

class ClientPhoneProfile(
    val profileId: UUID
) {
    //No Args Constructor kept private. Is used for the empty() funcitonality. Use the NIL-UUID
    private constructor() : this(UUID.fromString("00000000-0000-0000-0000-000000000000"))

    companion object {
        // Empty Profile for "null" cases
        @JvmStatic
        fun empty() = ClientPhoneProfile()

        @JvmStatic
        val STREAM_CODEC: StreamCodec<ByteBuf, ClientPhoneProfile> = StreamCodec.composite(
            UUIDUtil.STREAM_CODEC, ClientPhoneProfile::profileId, ::ClientPhoneProfile
        )
    }

}
