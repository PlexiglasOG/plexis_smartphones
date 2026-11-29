package de.plexiglasog.plexis_smartphones.mixin;

import de.plexiglasog.plexis_smartphones.items.phone.PhoneItem;
import de.plexiglasog.plexis_smartphones.util.phone.PhoneProfile;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
public class ServerPlayerMixin {
    @Inject(at = @At("HEAD"), method = "openItemGui")
    private void accessServerPhoneGui(ItemStack itemStack, InteractionHand hand, CallbackInfo info) {
        if (itemStack.getItem() instanceof PhoneItem) {
            ServerPlayer player = (ServerPlayer) (Object) this;
            PhoneProfile profile = PhoneItem.phoneProfile(itemStack, player);
        }
    }
}