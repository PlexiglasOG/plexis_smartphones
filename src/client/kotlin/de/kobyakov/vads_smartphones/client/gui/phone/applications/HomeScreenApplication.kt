package de.kobyakov.vads_smartphones.client.gui.phone.applications

import de.kobyakov.vads_smartphones.client.gui.layout.CustomizableScrollableLayout
import de.kobyakov.vads_smartphones.client.gui.widget.scroll.ScrollbarSettingsUtils
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.Font
import net.minecraft.client.gui.components.Button
import net.minecraft.client.gui.components.StringWidget
import net.minecraft.client.gui.layouts.Layout
import net.minecraft.client.gui.layouts.LinearLayout
import net.minecraft.network.chat.Component

fun createCustomizableScrollBarForHomescreen(
    minecraft: Minecraft,
    content: Layout,
    maxWidth: Int,
    maxHeight: Int
): CustomizableScrollableLayout {
    return CustomizableScrollableLayout.builder()
        .minecraft(minecraft)
        .content(content)
        .maxWidth(maxWidth)
        .maxHeight(maxHeight)
        .scrollbarSpacing(2)
        //TODO: Investigate why this ReserveStartegy renders wrong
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

fun homeScreenContent(width: Int, font: Font): Layout {
    val content = LinearLayout.vertical().spacing(2)
    content.addChild(
        StringWidget(
            Component.translatable("debug"),
            font
        ).also { it.setMaxWidth(width) })
    content.addChild(
        Button.builder(Component.translatable("test"), { btn -> }).width(width).build()
    )
    content.addChild(
        Button.builder(Component.translatable("test"), { btn -> }).width(width).build()
    )
    content.addChild(
        Button.builder(Component.translatable("test"), { btn -> }).width(width).build()
    )
    content.addChild(
        Button.builder(Component.translatable("test"), { btn -> }).width(width).build()
    )
    content.addChild(
        Button.builder(Component.translatable("test"), { btn -> }).width(width).build()
    )
    content.addChild(
        Button.builder(Component.translatable("test"), { btn -> }).width(width).build()
    )
    content.addChild(
        Button.builder(Component.translatable("test")) { btn -> }.width(width).build()
    )
    content.addChild(
        Button.builder(Component.translatable("test"), { btn -> }).width(width).build()
    )
    content.addChild(
        Button.builder(Component.translatable("test"), { btn -> }).width(width).build()
    )
    content.addChild(
        Button.builder(Component.translatable("test"), { btn -> }).width(width).build()
    )

    return content
}