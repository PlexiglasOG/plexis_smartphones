package de.plexiglasog.plexis_smartphones.client.mixin;

import de.plexiglasog.plexis_smartphones.client.gui.phone.PhoneScreen;
import de.plexiglasog.plexis_smartphones.items.phone.PhoneItem;
import de.plexiglasog.plexis_smartphones.util.phone.PhoneProfile;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalPlayer.class)
public class LocalPlayerMixin {

    @Shadow
    @Final
    protected Minecraft minecraft;

    @Inject(at = @At("HEAD"), method = "openItemGui")
    private void allowAccessToPhoneItem(ItemStack itemStack, InteractionHand hand, CallbackInfo info) {
        if (itemStack.getItem() instanceof PhoneItem phone) {
            Gui gui = this.minecraft.gui;
            Player player = this.minecraft.player;
            if (gui.screen() != null || player == null) return;
            //Get the Profile of the Phone
            PhoneProfile profile = phone.phoneProfile(itemStack);
            gui.setScreen(PhoneScreen.fromProfile(profile, player));
            //TODO: Add logic

            // Ignore IDE warning, as we insert the return into a place where it will not be the last in a Method.
            return;
        }
        // Else assume it is a writable book, so ignore
    }
}