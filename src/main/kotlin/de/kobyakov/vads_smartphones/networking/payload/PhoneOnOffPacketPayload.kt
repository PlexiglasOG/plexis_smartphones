package de.kobyakov.vads_smartphones.networking.payload

import de.kobyakov.vads_smartphones.VadsSmartphones
import net.minecraft.network.codec.ByteBufCodecs
import net.minecraft.network.codec.StreamCodec
import net.minecraft.network.protocol.common.custom.CustomPacketPayload
import net.minecraft.world.item.ItemStack

data class PhoneOnOffPacketPayload(val onOff: Boolean, val targetItemStack: ItemStack, val gameTime: Long) :
    CustomPacketPayload {
    companion object {
        @JvmStatic
        val PHONE_ON_OFF_PACKET = VadsSmartphones.id("phone_on_off_packet")

        val TYPE: CustomPacketPayload.Type<PhoneOnOffPacketPayload> = CustomPacketPayload.Type(PHONE_ON_OFF_PACKET)

        val CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL,
            PhoneOnOffPacketPayload::onOff,
            ItemStack.STREAM_CODEC,
            PhoneOnOffPacketPayload::targetItemStack,
            ByteBufCodecs.LONG,
            PhoneOnOffPacketPayload::gameTime,
            ::PhoneOnOffPacketPayload
        )
    }

    override fun type(): CustomPacketPayload.Type<out CustomPacketPayload> {
        return TYPE
    }
}
