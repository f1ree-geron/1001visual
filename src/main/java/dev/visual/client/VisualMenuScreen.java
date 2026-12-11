package dev.visual.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class VisualMenuScreen extends Screen {
    private static final int PANEL_WIDTH = 220;
    private static final int ROW_HEIGHT = 24;

    public VisualMenuScreen() {
        super(Text.literal("1001Visual"));
    }

    @Override
    protected void init() {
        int left = (width - PANEL_WIDTH) / 2;
        int top = (height - 220) / 2;
        int y = top + 34;

        addToggle(left + 12, y, "HUD", VisualClient.hudEnabled(), VisualClient::setHudEnabled); y += ROW_HEIGHT;
        addToggle(left + 12, y, "Target HUD", VisualClient.targetHudEnabled(), VisualClient::setTargetHudEnabled); y += ROW_HEIGHT;
        addToggle(left + 12, y, "Hit Effects", VisualClient.hitEffectsEnabled(), VisualClient::setHitEffectsEnabled); y += ROW_HEIGHT;
        addToggle(left + 12, y, "Tracers (render hook pending)", VisualClient.isTracersEnabled(), VisualClient::setTracersEnabled); y += ROW_HEIGHT;
        addToggle(left + 12, y, "Chams (render hook pending)", VisualClient.isChamsEnabled(), VisualClient::setChamsEnabled); y += ROW_HEIGHT;
        addToggle(left + 12, y, "Motion Blur (shader pending)", VisualClient.isMotionBlurEnabled(), VisualClient::setMotionBlurEnabled);
        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), button -> close())
                .dimensions(left + 12, top + 190, PANEL_WIDTH - 24, 20).build());
    }

    private void addToggle(int x, int y, String label, boolean initial, java.util.function.Consumer<Boolean> setter) {
        addDrawableChild(ButtonWidget.builder(toggleText(label, initial), button -> {
            boolean next = !button.getMessage().getString().endsWith("ON");
            setter.accept(next);
            button.setMessage(toggleText(label, next));
        }).dimensions(x, y, PANEL_WIDTH - 24, 20).build());
    }

    private static Text toggleText(String label, boolean enabled) {
        return Text.literal(label + ": " + (enabled ? "ON" : "OFF"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int left = (width - PANEL_WIDTH) / 2;
        int top = (height - 220) / 2;
        context.fill(left, top, left + PANEL_WIDTH, top + 220, 0xF0181818);
        context.drawBorder(left, top, PANEL_WIDTH, 220, 0xFFFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, top + 10, 0xFFFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() { return false; }
}
