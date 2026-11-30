package de.plexiglasog.plexis_smartphones.client.mixin;

import de.plexiglasog.plexis_smartphones.client.gui.phone.PhoneScreen;
import de.plexiglasog.plexis_smartphones.items.phone.PhoneItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static de.plexiglasog.plexis_smartphones.items.phone.PhoneItem.phoneProfile;

@Mixin(LocalPlayer.class)
public class LocalPlayerMixin {

    @Shadow
    @Final
    protected Minecraft minecraft;

    @Inject(at = @At("HEAD"), method = "openItemGui")
    private void allowAccessToPhoneItem(ItemStack itemStack, InteractionHand hand, CallbackInfo info) {
        if (itemStack.getItem() instanceof PhoneItem) {
            LocalPlayer player = (LocalPlayer) (Object) this;
            Gui gui = this.minecraft.gui;
            if (gui.screen() != null || player == null) return;
            // Initialize phone profile if not existent
            // Ignore return type, not needed for this case
            phoneProfile(itemStack, player);
            // Set screen
            gui.setScreen(PhoneScreen.fromItemStack(itemStack));
            //TODO: Add logic

            // Ignore IDE warning, as we insert the return into a place where it will not be the last in a Method.
            return;
        }
        // Else assume it is a writable book, so ignore
    }
}