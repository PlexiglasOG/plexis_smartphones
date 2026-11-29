package de.plexiglasog.plexis_smartphones.items.phone

import de.plexiglasog.plexis_smartphones.PlexisSmartphones
import de.plexiglasog.plexis_smartphones.data.PlexisSmartphonesDataComponents
import de.plexiglasog.plexis_smartphones.statistics.PHONES_CREATED
import de.plexiglasog.plexis_smartphones.statistics.PHONE_OPENED
import de.plexiglasog.plexis_smartphones.util.phone.PhoneProfile
import net.minecraft.core.component.DataComponents
import net.minecraft.server.level.ServerLevel
import net.minecraft.server.level.ServerPlayer
import net.minecraft.stats.Stats
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResult
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.EquipmentSlot
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.component.DyedItemColor
import net.minecraft.world.level.Level

class PhoneItem : Item {

    constructor(properties: Properties, phoneColor: DyedItemColor, singleChargeDuration: Int) : super(
        properties
            // Intially the phone is off. We also ensure here that we definitely have!!! the component
            .component(PlexisSmartphonesDataComponents.PHONE_ON_OFF, false)
            // Ensure the backup color of White
            .component(DataComponents.DYED_COLOR, phoneColor)
            .stacksTo(1)
            // 100 Percent charged
            .durability(100)
    ) {
        this.singleChargeDuration = singleChargeDuration
        this.chargeDurationTick = this.singleChargeDuration
    }

    constructor(properties: Properties, singleChargeDuration: Int = 1200) :
            this(properties, DyedItemColor(0xFFFFFF), singleChargeDuration)

    // Battery Life (Default) = 118800 ticks (1 Hour 39 minutes minutes) (99 * 1200)
    private val singleChargeDuration: Int // Default = 1200
    private var outOfCharge = true
        get() = field

    override fun use(level: Level, player: Player, hand: InteractionHand): InteractionResult {
        val itemStack = player.getItemInHand(hand);
        player.openItemGui(itemStack, hand);
        player.awardStat(Stats.ITEM_USED.get(this));
        player.awardStat(PHONE_OPENED)
        return InteractionResult.SUCCESS;
    }

    // Used ONLY in inventoryTick
    private var chargeDurationTick: Int

    override fun inventoryTick(itemStack: ItemStack, level: ServerLevel, owner: Entity, slot: EquipmentSlot?) {
        super.inventoryTick(itemStack, level, owner, slot)
        // We know both components have to have been initialized
        val powerStatus = itemStack.get(PlexisSmartphonesDataComponents.PHONE_ON_OFF)!!
        val durabilityLeft = itemStack.get(DataComponents.DAMAGE)!!
        if (powerStatus && durabilityLeft > 1) {
            chargeDurationTick--
            if (chargeDurationTick <= 0) {
                itemStack.hurtAndBreak(1, owner as LivingEntity, slot!!)
                chargeDurationTick = singleChargeDuration
            }
        }
        if (powerStatus && durabilityLeft == 1) {
            itemStack.set(PlexisSmartphonesDataComponents.PHONE_ON_OFF, false)
            outOfCharge = true
        }

    }

    companion object {
        @JvmStatic
        fun phoneProfile(stack: ItemStack, player: Player?): PhoneProfile {
            if (stack.has(PlexisSmartphonesDataComponents.PHONE_PROFILE)) {
                // We always create a non-null profile so this should NOT happen.
                // But just in case, we will return an empty one if it happens to be null. The phone will break in that case
                return stack.get(PlexisSmartphonesDataComponents.PHONE_PROFILE) ?: run {
                    PlexisSmartphones.LOGGER.error("Found Data component but was null. Returned empty")
                    return PhoneProfile.empty()
                }
            }
            return PhoneProfile.random().also {
                stack.set(PlexisSmartphonesDataComponents.PHONE_PROFILE, it)
                //Increment the counter if it is a new phone
                if (player is ServerPlayer) {
                    player.awardStat(PHONES_CREATED)
                }
            }
        }
    }
}