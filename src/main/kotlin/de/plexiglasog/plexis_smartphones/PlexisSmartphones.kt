package de.plexiglasog.plexis_smartphones

import de.plexiglasog.plexis_smartphones.data.PlexisSmartphonesDataComponents.registerDataComponents
import de.plexiglasog.plexis_smartphones.items.initializeItems
import de.plexiglasog.plexis_smartphones.networking.initializeNetworking
import de.plexiglasog.plexis_smartphones.statistics.initializeStats
import net.fabricmc.api.ModInitializer
import net.minecraft.resources.Identifier
import org.slf4j.Logger
import org.slf4j.LoggerFactory

object PlexisSmartphones : ModInitializer {
    const val MOD_ID: String = "plexis_smartphones"

    val LOGGER: Logger = LoggerFactory.getLogger(MOD_ID)

    override fun onInitialize() {
        // This code runs as soon as Minecraft is in a mod-load-ready state.
        // However, some things (like resources) may still be uninitialized.
        // Proceed with mild caution.
        registerDataComponents()
        initializeNetworking()
        initializeItems()
        initializeStats()

        LOGGER.info("Loaded Plexi's Smartphones :)")
    }

    fun id(path: String): Identifier = Identifier.fromNamespaceAndPath(MOD_ID, path)
}
