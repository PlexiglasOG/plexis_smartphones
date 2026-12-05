package de.kobyakov.vads_smartphones.client.gui.widget.background;

import net.minecraft.resources.Identifier;

/**
 * Marker class, allows polymorphic handling of background images for GUI elements
 */
public interface BackgroundImageCompatible {
    /**
     * Sets the background of a GUI to the specified image located at the texute
     *
     * @param backgroundTexture Texture for the background Image
     */
    void setBackground(final Identifier backgroundTexture);
}
