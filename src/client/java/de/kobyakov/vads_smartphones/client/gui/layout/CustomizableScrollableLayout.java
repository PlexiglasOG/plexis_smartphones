package de.kobyakov.vads_smartphones.client.gui.layout;

import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.layouts.Layout;
import net.minecraft.client.gui.layouts.LayoutElement;

import java.util.function.Consumer;

public class CustomizableScrollableLayout implements Layout {

    @Override
    public void visitChildren(Consumer<LayoutElement> layoutElementVisitor) {

    }

    @Override
    public void setX(int x) {

    }

    @Override
    public void setY(int y) {

    }

    @Override
    public int getX() {
        return 0;
    }

    @Override
    public int getY() {
        return 0;
    }

    @Override
    public int getWidth() {
        return 0;
    }

    @Override
    public int getHeight() {
        return 0;
    }

    @Override
    public void setPosition(int x, int y) {
        Layout.super.setPosition(x, y);
    }

    @Override
    public void visitWidgets(Consumer<AbstractWidget> widgetVisitor) {
        Layout.super.visitWidgets(widgetVisitor);
    }

    @Override
    public void arrangeElements() {
        Layout.super.arrangeElements();
    }

    @Override
    public void removeChildren() {

    }
}
