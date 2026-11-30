package de.plexiglasog.plexis_smartphones.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import de.plexiglasog.plexis_smartphones.PlexisSmartphones;
import de.plexiglasog.plexis_smartphones.items.phone.PhoneItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.TooltipDisplay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import java.util.function.Consumer;

@Mixin(ItemStack.class)
public abstract class ItemStackTooltipPhoneItemMixin {

    @Shadow
    public abstract Item getItem();

    @Shadow
    public abstract int getMaxDamage();

    @Shadow
    public abstract int getDamageValue();

    @WrapOperation(
            method = "addDetailsToTooltip",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/ItemStack;isDamaged()Z"
            )
    )
    private boolean overrideCustomItemDurability(
            ItemStack instance,
            Operation<Boolean> original,
            @Local(argsOnly = true, name = "display") TooltipDisplay display,
            @Local(argsOnly = true, name = "builder") Consumer<Component> builder
    ) {
        if (this.getItem() instanceof PhoneItem) {
            if (original.call(instance) && display.shows(DataComponents.DAMAGE)) {
                builder.accept(
                        Component.translatable("tooltip." + PlexisSmartphones.MOD_ID + ".phone_charge", new Object[]{this.getMaxDamage() - this.getDamageValue(), this.getMaxDamage()})
                );
            }
            // Return false so vanilla skips its own `builder.accept(Component.translatable("item.durability", ...))`
            // while still continuing to the registry ID and component count lines below.
            return false;
        }

        return original.call(instance);
    }
}
