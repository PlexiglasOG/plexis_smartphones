package de.plexiglasog.plexis_smartphones.client.gui.phone

import de.plexiglasog.plexis_smartphones.PlexisSmartphones
import de.plexiglasog.plexis_smartphones.util.phone.PhoneProfile
import net.minecraft.client.gui.Font
import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.client.gui.components.Renderable
import net.minecraft.client.gui.screens.Screen
import net.minecraft.client.renderer.RenderPipelines
import net.minecraft.network.chat.Component
import net.minecraft.world.entity.player.Player


open class PhoneScreen(
    val profile: PhoneProfile,
    val phoneColor: Int,
    title: Component
) : Screen(title) {

    // Default texture size
    // Keep it for simplicity!
    protected val textureHeight = 200
    protected val textureWidth = 100

    // Item Screen / Display
    // We need to retain the 1:2 ratio of the phone
    protected val phoneItemDisplayWidth = 94
    protected val phoneItemDisplayHeight = 188

    // Item Background
    protected val phoneItemBackgroundWidth = 100
    protected val phoneItemBackgroundHeight = 200

    override fun init() {
        super.init()
        this.addRenderableOnly(
            DebugLabel(
                profile.profileId.toString(),
                (this.width - this.font.width(profile.profileId.toString())) / 2,
                13,
                this.font
            )
        )
    }

    override fun extractBackground(graphics: GuiGraphicsExtractor, mouseX: Int, mouseY: Int, a: Float) {
        // Ensure this stays so that we keep the other extract-BlaBlaBlas.
        // Doing main logic here ensures the background behind the Phone Screen stays rendered at the top (Stack principle)
        super.extractBackground(graphics, mouseX, mouseY, a)
        val x = (this.width - phoneItemDisplayWidth) / 2
        val y = (this.height - phoneItemDisplayHeight) / 2

        graphics.blit(
            RenderPipelines.GUI_TEXTURED,
            PHONE_GUI_SCREEN_OFF_TEXTURE,
            x, y,
            0f, 0f,
            phoneItemDisplayWidth, phoneItemDisplayHeight,
            // Source cutout + Whole Texture
            textureWidth, textureHeight,
            textureWidth, textureHeight
        )
        graphics.blit(
            RenderPipelines.GUI_TEXTURED,
            PHONE_GUI_CORNERS_TEXTURE,
            x, y,
            0f, 0f,
            phoneItemDisplayWidth, phoneItemDisplayHeight,
            textureWidth, textureHeight,
            textureWidth, textureHeight,
            phoneColor
        )
    }

    //Is rendered BEFORE the rest of extractBackgorund
    override fun extractTransparentBackground(graphics: GuiGraphicsExtractor) {
        // get middle of screen
        val x = (this.width - phoneItemBackgroundWidth) / 2
        val y = (this.height - phoneItemBackgroundHeight) / 2
        // Only darken the background for the screen GUI
//        graphics.fillGradient(
//            x, y,
//            x + phoneItemBackgroundWidth, y + phoneItemBackgroundHeight,
//            -1072689136, -804253680
//        )
        graphics.blit(
            RenderPipelines.GUI_TEXTURED,
            PHONE_GUI_BACKGROUND_TEXTURE,
            x, y,
            0f, 0f,
            phoneItemBackgroundWidth, phoneItemBackgroundHeight,
            textureWidth, textureHeight,
            phoneColor
        )
    }

    override fun isInGameUi(): Boolean {
        return true
    }

    companion object {
        @JvmStatic
        fun fromProfile(profile: PhoneProfile, player: Player, phoneColor: Int): PhoneScreen {
            return PhoneScreen(
                profile,
                phoneColor,
                Component.empty()
            )
        }

        private val DEBUG_DISPLAY_TEXTURE = PlexisSmartphones.id("textures/gui/phone_gui_screen.png")
        private val PHONE_GUI_BACKGROUND_TEXTURE = PlexisSmartphones.id("textures/gui/phone_background_colorless.png")
        private val PHONE_GUI_CORNERS_TEXTURE =
            PlexisSmartphones.id("textures/gui/phone_foreground_corners_colorless.png")
        private val PHONE_GUI_SCREEN_OFF_TEXTURE = PlexisSmartphones.id("textures/gui/phone_screen_off.png")
    }

    private class DebugLabel(
        private val text: String,
        private val x: Int,
        private val y: Int,
        private val font: Font
    ) : Renderable {
        override fun extractRenderState(graphics: GuiGraphicsExtractor, mouseX: Int, mouseY: Int, a: Float) {
            graphics.text(
                this.font,
                this.text,
                //(IMAGE_WIDTH / 2) - (this.font.width(profileUUIDString) / 4),
                this.x,
                this.y,
                0xFFFFFFFF.toInt(),
                false
            )
        }
    }
}