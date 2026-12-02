package de.kobyakov.vads_smartphones.client.gui.widget.scroll;

import net.minecraft.client.gui.components.AbstractScrollArea;
import net.minecraft.resources.Identifier;

public class ScrollbarSettingsUtils {
    // Default Minecraft Scroller Sprites. Kept private.
    private static final Identifier SCROLLER_SPRITE = Identifier.withDefaultNamespace("widget/scroller");
    private static final Identifier SCROLLER_BACKGROUND_SPRITE = Identifier.withDefaultNamespace("widget/scroller_background");


    /**
     * Create ScrollbarSettings with custom width etc
     *
     * @return custom ScrollbarSettings with default textures
     */
    public static AbstractScrollArea.ScrollbarSettings settingsWithDefaultScroller(
            final int scrollbarWidth,
            final int scrollbarMinHeight,
            final int scrollRate,
            final boolean resizingScrollbar
    ) {
        return new AbstractScrollArea.ScrollbarSettings(
                SCROLLER_SPRITE,
                null,
                SCROLLER_BACKGROUND_SPRITE,
                scrollbarWidth,
                scrollbarMinHeight,
                scrollRate,
                resizingScrollbar
        );
    }
}
