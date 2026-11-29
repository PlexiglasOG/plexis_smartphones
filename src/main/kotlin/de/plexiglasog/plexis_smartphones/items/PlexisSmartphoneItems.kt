package de.plexiglasog.plexis_smartphones.items

import de.plexiglasog.plexis_smartphones.PlexisSmartphones.LOGGER
import de.plexiglasog.plexis_smartphones.PlexisSmartphones.MOD_ID
import de.plexiglasog.plexis_smartphones.items.phone.PhoneItem
import de.plexiglasog.plexis_smartphones.util.IdUtils
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.Item
import java.util.function.Function


val DEBUG_PHONE = registerItem(
    IdUtils.createItemResourceKey("plex_phone"),
    ::PhoneItem,
    Item.Properties()
)

private fun registerItem(
    itemKey: ResourceKey<Item>,
    itemFactory: Function<Item.Properties, Item>,
    settings: Item.Properties
): Item {
    val item = itemFactory.apply(settings.setId(itemKey))
    Registry.register(BuiltInRegistries.ITEM, itemKey, item)
    return item;
}

// The loader for all Items. Will be initialized on start.
fun initializeItems() {
    LOGGER.info("Loaded Items for $MOD_ID")
}