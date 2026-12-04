package de.kobyakov.vads_smartphones.client.gui.phone.applications

import de.kobyakov.vads_smartphones.client.gui.layout.CustomizableScrollableLayout
import de.kobyakov.vads_smartphones.client.gui.widget.scroll.ScrollbarSettingsUtils
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.layouts.Layout

fun createCustomizableScrollBarForHomescreen(minecraft: Minecraft, content: Layout,maxWidth: Int, maxHeight: Int ) : CustomizableScrollableLayout {
    return CustomizableScrollableLayout.builder()
        .minecraft(minecraft)
        .content(content)
        .maxWidth(maxWidth)
        .maxHeight(maxHeight)
        .scrollbarSpacing(2)
        .reserveStrategy(CustomizableScrollableLayout.ReserveStrategy.BOTH)
        .scrollbarSettings(
            ScrollbarSettingsUtils.settingsWithDefaultScroller(
                5,
                32,
                10,
                true
            )
        )
        .build()
}