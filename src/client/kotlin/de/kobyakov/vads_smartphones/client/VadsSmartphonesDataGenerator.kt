package de.kobyakov.vads_smartphones.client

import de.kobyakov.vads_smartphones.client.datagen.VadsSmartphonesRecipeProvider
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator

object VadsSmartphonesDataGenerator : DataGeneratorEntrypoint {
    override fun onInitializeDataGenerator(fabricDataGenerator: FabricDataGenerator) {
        val pack = fabricDataGenerator.createPack()
        pack.addProvider(::VadsSmartphonesRecipeProvider)
    }
}