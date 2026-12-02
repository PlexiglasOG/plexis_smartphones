package de.kobyakov.vads_smartphones.client.gui.widget;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;

//TODO: Allow custom background with the ImageWidget
public class ImageWidget extends AbstractWidget {
    
    public ImageWidget(int x, int y, int width, int height, Component message) {
        super(x, y, width, height, message);
    }

    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {

    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {

    }
}
