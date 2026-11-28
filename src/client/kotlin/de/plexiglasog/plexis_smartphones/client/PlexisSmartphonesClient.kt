package de.plexiglasog.plexis_smartphones.client

import de.plexiglasog.plexis_smartphones.client.gui.registerMenuTypes
import de.plexiglasog.plexis_smartphones.client.keybind.initializeKeyinds
import net.fabricmc.api.ClientModInitializer

object PlexisSmartphonesClient : ClientModInitializer {
    override fun onInitializeClient() {
        // This entrypoint is suitable for setting up client-specific logic, such as rendering.
        initializeKeyinds()
        registerMenuTypes()
    }
}