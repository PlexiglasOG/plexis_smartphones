package de.kobyakov.vads_smartphones.client.gui.layout;

import de.kobyakov.vads_smartphones.client.TextureUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractContainerWidget;
import net.minecraft.client.gui.components.AbstractScrollArea;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.layouts.Layout;
import net.minecraft.client.gui.layouts.LayoutElement;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.navigation.ScreenDirection;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;


public class CustomizableScrollableLayout implements Layout {

    @Nullable
    private Identifier backgroundTexture;
    private int[] backgroundTextureDimensions;
    private final Layout content;
    private final Container container;
    private final int scrollbarSpacing;
    private final ReserveStrategy reserveStrategy;
    private int minWidth;
    private int maxWidth;
    private int minHeight;
    private int maxHeight;

    private CustomizableScrollableLayout(
            @NotNull final Minecraft minecraft,
            final AbstractScrollArea.ScrollbarSettings scrollbarSettings,
            @Nullable final Identifier backgroundTexture,
            @NotNull final Layout content,
            final Integer scrollbarSpacing,
            final Component message, ReserveStrategy reserveStrategy,
            final int maxHeight,
            final int maxWidth
    ) {
        this.scrollbarSpacing = scrollbarSpacing == null ? 0 : scrollbarSpacing;
        if (backgroundTexture != null) {
            this.setBackgroundTexture(backgroundTexture);
        }
        this.content = content;
        this.reserveStrategy = reserveStrategy;
        this.maxHeight = maxHeight;
        this.maxWidth = maxWidth;
        this.container = new Container(
                minecraft,
                maxWidth,
                maxHeight,
                // Ensure a default setting
                scrollbarSettings == null ? AbstractScrollArea.defaultSettings(10) : scrollbarSettings,
                backgroundTexture,
                message
        );
    }

    public void setBackgroundTexture(@NotNull final Identifier textureId) {
        this.backgroundTexture = textureId;
        this.backgroundTextureDimensions = TextureUtils.getTextureSize(textureId);
    }

    public void setMinWidth(final int minWidth) {
        this.minWidth = minWidth;
        this.container.setWidth(Math.max(this.content.getWidth(), minWidth));
    }

    public void setMaxWidth(final int maxWidth) {
        this.maxWidth = maxWidth;
        this.container.setWidth(Math.max(this.content.getWidth(), maxWidth));
    }

    public void setMinHeight(final int minHeight) {
        this.minHeight = minHeight;
        this.container.setHeight(Math.max(this.content.getHeight(), minHeight));
    }

    public void setMaxHeight(final int maxHeight) {
        this.maxHeight = maxHeight;
        this.container.setHeight(Math.min(this.content.getHeight(), maxHeight));
        this.container.refreshScrollAmount();
    }

    @Override
    public void arrangeElements() {
        this.content.arrangeElements();
        int contentWidth = this.content.getWidth();

        int scrollbarReserve = switch (this.reserveStrategy) {
            case LEFT, RIGHT -> this.container.scrollbarReserve();
            case BOTH -> this.container.scrollbarReserve() * 2;
            case NONE -> 0;
        };

        this.container.setWidth(Math.max(contentWidth, this.minWidth) + scrollbarReserve);
        this.container.setHeight(Math.clamp(this.container.getHeight(), this.minHeight, this.maxHeight));
        this.container.refreshChildren();
        this.container.refreshScrollAmount();
    }

    @Override
    public void visitChildren(final Consumer<LayoutElement> layoutElementVisitor) {
        layoutElementVisitor.accept(this.container);
    }

    @Override
    public void removeChildren() {
        this.container.children().clear();
        this.content.removeChildren();
    }

    @Override
    public void setX(int x) {
        this.container.setX(x);
    }

    @Override
    public void setY(int y) {
        this.container.setY(y);
    }

    @Override
    public int getX() {
        return this.container.getX();
    }

    @Override
    public int getY() {
        return this.container.getY();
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

    public double getScrollAmount() {
        return this.container.scrollAmount();
    }

    private class Container extends AbstractContainerWidget {

        private final Minecraft minecraft;
        private final List<AbstractWidget> children = new ArrayList<>();

        private Container(
                final Minecraft minecraft,
                final int width,
                final int height,
                final AbstractScrollArea.ScrollbarSettings scrollbarSettings,
                @Nullable final Identifier backgroundImageTexture,
                final Component message
        ) {
            super(0, 0, width, height, message, scrollbarSettings);
            this.minecraft = minecraft;
            this.refreshChildren();
        }

        public void refreshChildren() {
            this.children.clear();
            CustomizableScrollableLayout.this.content.visitWidgets(this.children::add);
        }

        @Override
        protected int contentHeight() {
            return CustomizableScrollableLayout.this.content.getHeight();
        }

        @Override
        protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
            graphics.enableScissor(this.getX(), this.getY(), this.getX() + this.width, this.getY() + this.height);


            //Manually print the background picture if possible
            if (CustomizableScrollableLayout.this.backgroundTexture != null) {
                graphics.blit(
                        RenderPipelines.GUI_TEXTURED,
                        CustomizableScrollableLayout.this.backgroundTexture,
                        this.getX(), this.getY(),
                        0, 0,
                        this.width, this.height,
                        CustomizableScrollableLayout.this.backgroundTextureDimensions[0],
                        CustomizableScrollableLayout.this.backgroundTextureDimensions[1]
                );
            }

            for (AbstractWidget child : this.children) {
                child.extractRenderState(graphics, mouseX, mouseY, a);
            }

            graphics.disableScissor();
            this.extractScrollbar(graphics, mouseX, mouseY);
        }

        @Override
        public ScreenRectangle getBorderForArrowNavigation(final ScreenDirection opposite) {
            GuiEventListener focused = this.getFocused();
            return focused != null
                    ? focused.getBorderForArrowNavigation(opposite)
                    : new ScreenRectangle(this.getX(), this.getY(), this.width, this.contentHeight()).getBorder(opposite);
        }

        @Override
        public void setFocused(final @org.jspecify.annotations.Nullable GuiEventListener focused) {
            super.setFocused(focused);
            if (focused != null && this.minecraft.getLastInputType().isKeyboard()) {
                ScreenRectangle area = this.getRectangle();
                ScreenRectangle focusedRect = focused.getRectangle();
                int topDelta = focusedRect.top() - area.top();
                int bottomDelta = focusedRect.bottom() - area.bottom();
                double scrollRate = this.scrollRate();
                if (topDelta < 0) {
                    this.setScrollAmount(this.scrollAmount() + topDelta - scrollRate);
                } else if (bottomDelta > 0) {
                    this.setScrollAmount(this.scrollAmount() + bottomDelta + scrollRate);
                }
            }
        }

        @Override
        public void setY(final int y) {
            super.setY(y);
            CustomizableScrollableLayout.this.content.setY(y - (int) this.scrollAmount());
        }

        @Override
        public void setX(final int x) {
            super.setX(x);
            CustomizableScrollableLayout.this.content.setX(x +
                    switch (CustomizableScrollableLayout.this.reserveStrategy) {
                        case RIGHT, NONE -> 0;
                        case LEFT, BOTH -> this.scrollbarReserve();
                    }
            );
        }

        @Override
        public void setScrollAmount(final double scrollAmount) {
            super.setScrollAmount(scrollAmount);
            CustomizableScrollableLayout.this.content.setY(this.getRectangle().top() - (int) this.scrollAmount());
        }

        @Override
        protected void updateWidgetNarration(NarrationElementOutput output) {
        }

        @Override
        public List<? extends GuiEventListener> children() {
            return this.children;
        }

        private int scrollbarReserve() {
            return CustomizableScrollableLayout.this.scrollbarSpacing + this.scrollbarWidth();
        }
    }

    public enum ReserveStrategy {
        RIGHT,
        LEFT,
        BOTH,
        NONE
    }

    public static CustomizableScrollableLayoutBuilder builder() {
        return new CustomizableScrollableLayoutBuilder();
    }

    //Allow building the CustomizableScrollableLayout only per builder.
    public static class CustomizableScrollableLayoutBuilder {
        private @NotNull Minecraft minecraft;
        private AbstractScrollArea.ScrollbarSettings scrollbarSettings;
        private @Nullable Identifier backgroundTexture;
        private @NotNull Layout content;
        private Integer scrollbarSpacing;
        private Component message;
        private ReserveStrategy reserveStrategy;
        private int maxHeight;
        private int maxWidth;

        CustomizableScrollableLayoutBuilder() {
        }

        public CustomizableScrollableLayoutBuilder minecraft(@NotNull Minecraft minecraft) {
            this.minecraft = minecraft;
            return this;
        }

        public CustomizableScrollableLayoutBuilder scrollbarSettings(AbstractScrollArea.ScrollbarSettings scrollbarSettings) {
            this.scrollbarSettings = scrollbarSettings;
            return this;
        }

        public CustomizableScrollableLayoutBuilder backgroundTexture(@Nullable Identifier backgroundTexture) {
            this.backgroundTexture = backgroundTexture;
            return this;
        }

        public CustomizableScrollableLayoutBuilder content(@NotNull Layout content) {
            this.content = content;
            return this;
        }

        public CustomizableScrollableLayoutBuilder scrollbarSpacing(Integer scrollbarSpacing) {
            this.scrollbarSpacing = scrollbarSpacing;
            return this;
        }

        public CustomizableScrollableLayoutBuilder message(Component message) {
            this.message = message;
            return this;
        }

        public CustomizableScrollableLayoutBuilder reserveStrategy(ReserveStrategy reserveStrategy) {
            this.reserveStrategy = reserveStrategy;
            return this;
        }

        public CustomizableScrollableLayoutBuilder maxHeight(int maxHeight) {
            this.maxHeight = maxHeight;
            return this;
        }

        public CustomizableScrollableLayoutBuilder maxWidth(int maxWidth) {
            this.maxWidth = maxWidth;
            return this;
        }

        public CustomizableScrollableLayout build() {
            return new CustomizableScrollableLayout(this.minecraft, this.scrollbarSettings, this.backgroundTexture, this.content, this.scrollbarSpacing, this.message, this.reserveStrategy, this.maxHeight, this.maxWidth);
        }

        public String toString() {
            return "CustomizableScrollableLayout.CustomizableScrollableLayoutBuilder(minecraft=" + this.minecraft + ", scrollbarSettings=" + this.scrollbarSettings + ", backgroundTexture=" + this.backgroundTexture + ", content=" + this.content + ", scrollbarSpacing=" + this.scrollbarSpacing + ", message=" + this.message + ", reserveStrategy=" + this.reserveStrategy + ", maxWidth=" + this.maxWidth + ", maxHeight=" + this.maxHeight + ")";
        }
    }
}
