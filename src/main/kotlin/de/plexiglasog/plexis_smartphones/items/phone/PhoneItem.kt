package de.plexiglasog.plexis_smartphones.items.phone

import de.plexiglasog.plexis_smartphones.data.PlexisSmartphonesDataComponents
import de.plexiglasog.plexis_smartphones.util.phone.PhoneProfile
import net.minecraft.stats.Stats
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResult
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.Level

class PhoneItem(
    properties: Properties
) : Item(properties) {

    fun phoneProfile(stack: ItemStack): PhoneProfile {
        return stack.get(PlexisSmartphonesDataComponents.PHONE_PROFILE)
            ?: PhoneProfile.random().also {
                stack.set(PlexisSmartphonesDataComponents.PHONE_PROFILE, it)
            }
    }

    override fun use(level: Level, player: Player, hand: InteractionHand): InteractionResult {
        val itemStack = player.getItemInHand(hand);
        player.openItemGui(itemStack, hand);
        player.awardStat(Stats.ITEM_USED.get(this));
        return InteractionResult.SUCCESS;
    }
}

private fun Item.Properties.phoneProfile(profile: PhoneProfile): Item.Properties {
    return this.component(PlexisSmartphonesDataComponents.PHONE_PROFILE, profile)
}