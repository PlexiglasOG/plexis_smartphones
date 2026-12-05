package de.kobyakov.vads_smartphones.client.util

import de.kobyakov.vads_smartphones.client.gui.phone.PhoneScreen
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.components.StringWidget
import net.minecraft.client.gui.layouts.Layout
import net.minecraft.client.gui.layouts.LayoutElement
import net.minecraft.client.gui.layouts.LinearLayout
import net.minecraft.network.chat.Component

/**
 * Wrapper class for bundling the factory of a layout and the supplier for the layoutElements
 */
data class PhoneApplicationFactoryAndSupplierHolder(
    /**
     * Factory for creating the layout of the PhoneApplication. You don't have to utilize everything. All parameters
     * will be filled out by the PhoneScreen at least.
     */
    val layoutFactory: (minecraft: Minecraft, layoutElements: List<LayoutElement>, maxWidth: Int, maxHeight: Int) -> Layout,
    val layoutElementsSupplier: (phoneScreen: PhoneScreen) -> List<LayoutElement>
) {
    companion object {
        /**
         *  Extension function to execute the LayoutFactory
         */
        fun ((minecraft: Minecraft, layoutElements: List<LayoutElement>, maxWidth: Int, maxHeight: Int) -> Layout).construct(
            minecraft: Minecraft,
            layoutElements: List<LayoutElement>,
            maxWidth: Int,
            maxHeight: Int
        ): Layout {
            return this(minecraft, layoutElements, maxWidth, maxHeight)
        }

        /**
         * Extension function to execute the LayoutElement list supplier
         */
        fun ((phoneScreen: PhoneScreen) -> List<LayoutElement>).get(phoneScreen: PhoneScreen): List<LayoutElement> {
            return this(phoneScreen)
        }

        /**
         *  Fallback default
         */
        @JvmStatic
        fun empty(): PhoneApplicationFactoryAndSupplierHolder {
            return PhoneApplicationFactoryAndSupplierHolder(
                { _, layoutElements, _, _ ->
                    val layout = LinearLayout.horizontal()
                    layoutElements.forEach {
                        layout.addChild(it)
                    }
                    layout
                },
                { phoneScreen -> listOf(StringWidget(Component.literal("Default fallback"), phoneScreen.font)) }
            )
        }
    }
}
