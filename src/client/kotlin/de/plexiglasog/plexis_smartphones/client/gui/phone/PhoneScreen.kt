package de.plexiglasog.plexis_smartphones.client.gui.phone

import de.plexiglasog.plexis_smartphones.PlexisSmartphones
import de.plexiglasog.plexis_smartphones.util.phone.PhoneProfile
import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen
import net.minecraft.client.renderer.RenderPipelines
import net.minecraft.network.chat.Component
import net.minecraft.world.entity.player.Inventory
import net.minecraft.world.entity.player.Player


open class PhoneScreen(
    menu: PhoneMenu,
    inventory: Inventory,
    title: Component
) : AbstractContainerScreen<PhoneMenu>(menu, inventory, title) {

    private val TEXTURE = PlexisSmartphones.id("textures/gui/phone_gui_screen.png")
    protected val TEXTURE_HEIGHT = 200
    protected val TEXTURE_WIDTH = 100

    // We need to retain the 1:2 ratio of the phone
    protected val IMAGE_WIDTH = 88
    protected val IMAGE_HEIGHT = 176

    override fun extractBackground(graphics: GuiGraphicsExtractor, mouseX: Int, mouseY: Int, a: Float) {
        super.extractBackground(graphics, mouseX, mouseY, a)
        val x = (this.width - IMAGE_WIDTH) / 2
        val y = (this.height - IMAGE_HEIGHT) / 2

        graphics.blit(
            RenderPipelines.GUI_TEXTURED,
            TEXTURE,
            x, y,
            0f, 0f,
            IMAGE_WIDTH, IMAGE_HEIGHT,
            TEXTURE_WIDTH, TEXTURE_HEIGHT
        )
    }

    override fun extractTransparentBackground(graphics: GuiGraphicsExtractor) {
        // get middle of screen
        val x = (this.width - IMAGE_WIDTH) / 2
        val y = (this.height - IMAGE_HEIGHT) / 2
        // Only darken the background for the screen GUI
        graphics.fillGradient(
            x, y,
            x + IMAGE_WIDTH, y + IMAGE_HEIGHT,
            -1072689136, -804253680
        )
    }

    override fun extractLabels(graphics: GuiGraphicsExtractor, xm: Int, ym: Int) {
        val profileUUIDString = this.menu.profile.profileId.toString()

        //Overriden so "Inventory" Label is not drawn
        // Maybe keep the Title, did not decide yet (TODO)
        //graphics.text(this.font, this.title, this.titleLabelX, this.titleLabelY, -12566464, false)

        // Debug display Profile UUID
        graphics.text(
            this.font,
            profileUUIDString,
            (IMAGE_WIDTH / 2) - (this.font.width(profileUUIDString) / 4),
            -30,
            0xFFFFFFFF.toInt(),
            false
        )
    }

    companion object {
        @JvmStatic
        fun fromProfile(profile: PhoneProfile, player: Player): PhoneScreen {
            return PhoneScreen(
                PhoneMenu(
                    0,
                    player.inventory,
                    profile
                ),
                player.inventory,
                Component.empty()
            )
        }
    }
}