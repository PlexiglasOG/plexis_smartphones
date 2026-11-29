package de.plexiglasog.plexis_smartphones.client

import de.plexiglasog.plexis_smartphones.client.datagen.PlexisSmartphonesRecipeProvider
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator

object PlexisSmartphonesDataGenerator : DataGeneratorEntrypoint {
    override fun onInitializeDataGenerator(fabricDataGenerator: FabricDataGenerator) {
        val pack = fabricDataGenerator.createPack()
        pack.addProvider(::PlexisSmartphonesRecipeProvider)
    }
}