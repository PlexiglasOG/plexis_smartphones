package de.plexiglasog.plexis_smartphones.mixin;

import de.plexiglasog.plexis_smartphones.data.PlexisSmartphonesDataComponents;
import de.plexiglasog.plexis_smartphones.items.phone.PhoneItem;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Optional;

@Mixin(ItemEntity.class)
public abstract class ItemEntityPhoneItemMixin {

    @Inject(
            method = "tick",
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/Entity;tick()V",
                    shift = At.Shift.AFTER // We want to do the tick operation and THEN do our shit
            )
    )
    private void batteryDrainingFunctionButEntity(CallbackInfo ci) {
        // Copy the logic from PhoneItem.inventoryTick()
        ItemEntity phoneItemEntity = (ItemEntity) (Object) this;
        if (!(phoneItemEntity.getItem().getItem() instanceof PhoneItem)
                || phoneItemEntity.level().isClientSide()
        ) {
            return;
        }

        ItemStack phoneItemStack = phoneItemEntity.getItem();
        boolean powerStatus = Optional.ofNullable(phoneItemStack
                .get(PlexisSmartphonesDataComponents.getPHONE_ON_OFF())
        ).orElse(false);
        if (!powerStatus) return;

        long currentTick = phoneItemEntity.level().getGameTime();
        int duration = Optional.ofNullable(phoneItemStack.get(PlexisSmartphonesDataComponents.getCHARGE_DURATION_TICK())).orElse(-42);
        if (duration < 0) return;
        long lastDrainTick = Optional.ofNullable(
                phoneItemStack.get(PlexisSmartphonesDataComponents.getLAST_CHARGE_DRAIN_TICK())
        ).orElseGet(() -> {
            phoneItemStack.set(PlexisSmartphonesDataComponents.getLAST_CHARGE_DRAIN_TICK(), currentTick);
            return currentTick;
        });

        long elapsedTicks = currentTick - lastDrainTick;

        if (elapsedTicks >= duration) {
            phoneItemStack.set(PlexisSmartphonesDataComponents.getLAST_CHARGE_DRAIN_TICK(), currentTick);
            //Cast to int to round down
            int damageToApply = (int) (elapsedTicks / duration);
            if (phoneItemStack.getMaxDamage() - (damageToApply + phoneItemStack.getDamageValue()) < 1) {
                phoneItemStack.setDamageValue(phoneItemStack.getMaxDamage());
                phoneItemStack.set(PlexisSmartphonesDataComponents.getPHONE_ON_OFF(), false);
                phoneItemStack.set(PlexisSmartphonesDataComponents.getPHONE_OUT_OF_CHARGE(), true);
            } else {
                phoneItemStack.setDamageValue(phoneItemStack.getDamageValue() + damageToApply);
            }
        }
    }
    // Logic in PhoneItem.inventoryTick()
    //        if (level.isClientSide) return
    //        val powerStatus = itemStack.get(PHONE_ON_OFF) ?: return
    //        if (!powerStatus) return
    //        val currentTick = level.gameTime
    //
    //        val duration = itemStack.get(CHARGE_DURATION_TICK) ?: return
    //
    //        val lastDrainTick = itemStack.get(LAST_CHARGE_DRAIN_TICK)
    //            ?: currentTick.also {
    //                itemStack.set(LAST_CHARGE_DRAIN_TICK, it)
    //            }
    //        val elapsedTicks = currentTick - lastDrainTick
    //
    //        if (elapsedTicks >= duration) {
    //            itemStack.set(LAST_CHARGE_DRAIN_TICK, currentTick)
    //            val damageToApply = (elapsedTicks / duration).toInt()
    //            if (itemStack.maxDamage - (damageToApply + itemStack.damageValue) < 1) {
    //                itemStack.damageValue = 1;
    //                itemStack.set(PHONE_ON_OFF, false)
    //                itemStack.set(PHONE_OUT_OF_CHARGE, true)
    //            } else {
    //                itemStack.damageValue += damageToApply
    //            }
    //        }
}
