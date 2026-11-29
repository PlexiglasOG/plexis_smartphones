package de.plexiglasog.plexis_smartphones.client.mixin;

import de.plexiglasog.plexis_smartphones.client.gui.phone.PhoneScreen;
import de.plexiglasog.plexis_smartphones.items.phone.PhoneItem;
import de.plexiglasog.plexis_smartphones.util.phone.PhoneProfile;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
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
            //Get the Profile of the Phone
            // Initialize if not existent
            PhoneProfile profile = phoneProfile(itemStack, player);
            // Get phoneColor from the Component
            int phoneColor;
            try {
                phoneColor = itemStack.get(DataComponents.DYED_COLOR).rgb();
            } catch (NullPointerException _) {
                //Fallback to white
                phoneColor = 0xFFFFFF;
            }
            // Map RGB to ARGB
            phoneColor = 0xFF000000 | (phoneColor & 0x00FFFFFF);
            // Set screen
            gui.setScreen(PhoneScreen.fromProfile(
                    profile,
                    player,
                    phoneColor
            ));
            //TODO: Add logic

            // Ignore IDE warning, as we insert the return into a place where it will not be the last in a Method.
            return;
        }
        // Else assume it is a writable book, so ignore
    }
}