package dev.visual.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import org.lwjgl.glfw.GLFW;

public final class VisualClient implements ClientModInitializer {
    private static KeyBinding menuKey;
    private static boolean hudEnabled = true;
    private static boolean tracersEnabled = true;
    private static boolean targetHudEnabled = true;
    private static boolean hitEffectsEnabled = true;
    private static boolean chamsEnabled = false;
    private static boolean motionBlurEnabled = false;

    @Override
    public void onInitializeClient() {
        menuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.1001visual.menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.1001visual"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (menuKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new VisualMenuScreen());
                }
            }
        });

        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> renderHud(drawContext));

        // Local client-side hit particles. This does not alter server combat or damage.
        AttackEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (world.isClient && hitEffectsEnabled && client.world != null) {
                spawnHitParticles(entity);
            }
            return ActionResult.PASS;
        });
    }

    private static void spawnHitParticles(Entity entity) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null) return;
        double x = entity.getX();
        double y = entity.getBodyY(0.55);
        double z = entity.getZ();
        for (int i = 0; i < 8; i++) {
            double ox = (client.world.random.nextDouble() - 0.5) * 0.8;
            double oy = client.world.random.nextDouble() * 0.8;
            double oz = (client.world.random.nextDouble() - 0.5) * 0.8;
            client.world.addParticle(ParticleTypes.CRIT, x + ox, y + oy, z + oz, 0, 0.04, 0);
        }
    }

    private static void renderHud(DrawContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.world == null || !hudEnabled) return;

        int white = 0xFFFFFFFF;
        int shadow = 0xAA000000;
        int x = 8;
        int y = 8;

        context.fill(x - 4, y - 4, x + 112, y + 34, shadow);
        context.drawTextWithShadow(client.textRenderer, Text.literal("1001Visual"), x, y, white);
        context.drawTextWithShadow(client.textRenderer,
                Text.literal("FPS " + client.getCurrentFps()), x, y + 12, 0xFFE6E6E6);

        if (targetHudEnabled) {
            Entity target = client.targetedEntity;
            if (target instanceof LivingEntity living && living.isAlive()) {
                int tx = 8;
                int ty = context.getScaledWindowHeight() - forty();
                context.fill(tx - 4, ty - 4, tx + 150, ty + 36, shadow);
                context.drawTextWithShadow(client.textRenderer,
                        Text.literal("TARGET  " + living.getName().getString()), tx, ty, white);
                String hp = String.format(java.util.Locale.ROOT, "HP %.1f", living.getHealth());
                context.drawTextWithShadow(client.textRenderer, Text.literal(hp), tx, ty + 13, 0xFFE6E6E6);
            }
        }
    }

    private static int forty() { return 40; }

    static boolean isTracersEnabled() { return tracersEnabled; }
    static boolean isChamsEnabled() { return chamsEnabled; }
    static boolean isMotionBlurEnabled() { return motionBlurEnabled; }
    static void setHudEnabled(boolean value) { hudEnabled = value; }
    static void setTracersEnabled(boolean value) { tracersEnabled = value; }
    static void setTargetHudEnabled(boolean value) { targetHudEnabled = value; }
    static void setHitEffectsEnabled(boolean value) { hitEffectsEnabled = value; }
    static void setChamsEnabled(boolean value) { chamsEnabled = value; }
    static void setMotionBlurEnabled(boolean value) { motionBlurEnabled = value; }
    static boolean hudEnabled() { return hudEnabled; }
    static boolean targetHudEnabled() { return targetHudEnabled; }
    static boolean hitEffectsEnabled() { return hitEffectsEnabled; }
}
