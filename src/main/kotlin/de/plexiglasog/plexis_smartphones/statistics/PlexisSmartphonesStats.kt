package de.plexiglasog.plexis_smartphones.statistics

import de.plexiglasog.plexis_smartphones.PlexisSmartphones
import de.plexiglasog.plexis_smartphones.PlexisSmartphones.LOGGER
import de.plexiglasog.plexis_smartphones.PlexisSmartphones.MOD_ID
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.Identifier
import net.minecraft.stats.StatFormatter
import net.minecraft.stats.Stats

val PHONES_CREATED: Identifier = register("phones_created", StatFormatter.DEFAULT)
val PHONE_OPENED: Identifier = register("phone_opened", StatFormatter.DEFAULT)

private fun register(name: String, formatter: StatFormatter): Identifier {
    val id = PlexisSmartphones.id(name)
    Registry.register(BuiltInRegistries.CUSTOM_STAT, id, id)
    Stats.CUSTOM.get(id, formatter)
    return id;
}

fun initializeStats() {
    LOGGER.info("Initializing Statistics for $MOD_ID")
}