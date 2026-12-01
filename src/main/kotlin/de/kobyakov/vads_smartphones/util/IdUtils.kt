package de.kobyakov.vads_smartphones.util

import de.kobyakov.vads_smartphones.VadsSmartphones
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.Item

//Object to create the ResourceKeys for all my stuff
object IdUtils {
    fun createItemResourceKey(name: String): ResourceKey<Item> {
        return ResourceKey.create(Registries.ITEM, VadsSmartphones.id(name))
    }
}