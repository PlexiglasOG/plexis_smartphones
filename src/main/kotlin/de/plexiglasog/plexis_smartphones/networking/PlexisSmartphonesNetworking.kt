package de.plexiglasog.plexis_smartphones.networking

import de.plexiglasog.plexis_smartphones.PlexisSmartphones.LOGGER
import de.plexiglasog.plexis_smartphones.PlexisSmartphones.MOD_ID
import de.plexiglasog.plexis_smartphones.data.PlexisSmartphonesDataComponents
import de.plexiglasog.plexis_smartphones.data.PlexisSmartphonesDataComponents.LAST_CHARGE_DRAIN_TICK
import de.plexiglasog.plexis_smartphones.data.PlexisSmartphonesDataComponents.PHONE_TURNED_OFF_TICK
import de.plexiglasog.plexis_smartphones.networking.payload.PhoneOnOffPacketPayload
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking

fun initializeNetworking() {

    PayloadTypeRegistry.serverboundPlay().register(PhoneOnOffPacketPayload.TYPE, PhoneOnOffPacketPayload.CODEC)

    ServerPlayNetworking.registerGlobalReceiver(
        PhoneOnOffPacketPayload.TYPE
    ) { payload, _ ->
        //Has to be a packet to ensure synchronization between Client and Server
        payload.targetItemStack[PlexisSmartphonesDataComponents.PHONE_ON_OFF] = payload.onOff
        //Mirror logic from PhoneItem turnOn() / turnOff()
        //If onOff is true, it is turned
        if (payload.onOff) {
            if (!payload.targetItemStack.has(PHONE_TURNED_OFF_TICK)) {
                payload.targetItemStack[LAST_CHARGE_DRAIN_TICK] = payload.gameTime
            }
        }
        //If onOff is false, we want to turn off, therefore we need to update the turned off tick
        else {
            payload.targetItemStack[PHONE_TURNED_OFF_TICK] = payload.gameTime
        }
    }
    LOGGER.info("Initializing networking for $MOD_ID")
}