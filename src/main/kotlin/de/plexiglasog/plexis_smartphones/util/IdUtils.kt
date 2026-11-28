package de.plexiglasog.plexis_smartphones.util

import de.plexiglasog.plexis_smartphones.PlexisSmartphones
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.Item

//Object to create the ResourceKeys for all my stuff
object IdUtils {
    fun createItemResourceKey(name: String) : ResourceKey<Item> {
        return ResourceKey.create(Registries.ITEM, PlexisSmartphones.id(name))
    }
}