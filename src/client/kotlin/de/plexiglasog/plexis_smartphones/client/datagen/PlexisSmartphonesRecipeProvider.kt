package de.plexiglasog.plexis_smartphones.client.datagen

import de.plexiglasog.plexis_smartphones.items.DEBUG_PHONE
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider
import net.minecraft.advancements.Advancement
import net.minecraft.core.HolderLookup
import net.minecraft.core.registries.Registries
import net.minecraft.data.recipes.RecipeProvider
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.world.item.crafting.Recipe
import java.util.concurrent.CompletableFuture


class PlexisSmartphonesRecipeProvider(
    output: FabricPackOutput,
    registriesFuture: CompletableFuture<HolderLookup.Provider>
) : FabricRecipeProvider(output, registriesFuture) {

    override fun createRecipeProvider(
        registries: HolderLookup.Provider,
        recipes: BootstrapContext<Recipe<*>>,
        advancements: BootstrapContext<Advancement>
    ): RecipeProvider {
        return object : RecipeProvider(recipes, advancements) {
            override fun buildRecipes() {
                val itemLookup = registries.lookupOrThrow(Registries.ITEM)

                dyedItem(DEBUG_PHONE, "debug_phone")
            }
        }
    }

    override fun getName(): String {
        return "PlexisSmartphonesRecipeProvider"
    }
}