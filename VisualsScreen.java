package dev.bombel.visuals;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class VisualsScreen extends Screen {
    private String tab = "Combat";
    private int x, y, w = 330, h = 220;
    private final VisualConfig c = VisualConfig.INSTANCE;

    public VisualsScreen() {
        super(Text.literal("BombelVisuals"));
    }

    @Override
    protected void init() {
        x = (width - w) / 2;
        y = (height - h) / 2;
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        renderBackground(ctx, mouseX, mouseY, delta);
        ctx.fill(x, y, x + w, y + h, c.background);
        ctx.fill(x, y, x + w, y + 28, c.panel);
        ctx.fill(x, y + 27, x + w, y + 28, c.accent);
        ctx.drawText(textRenderer, "BOMBEL", x + 12, y + 9, c.text, true);
        ctx.drawText(textRenderer, "VISUALS", x + 67, y + 9, c.accent, true);

        String[] tabs = {"Combat", "World", "Player", "Themes"};
        int ty = y + 42;
        for (int i = 0; i < tabs.length; i++) {
            int color = tab.equals(tabs[i]) ? c.accent : c.muted;
            ctx.fill(x + 10, ty + i * 27, x + 104, ty + 22 + i * 27,
                    tab.equals(tabs[i]) ? c.panel : c.background);
            ctx.drawText(textRenderer, tabs[i], x + 20, ty + 7 + i * 27, color, true);
        }

        ctx.drawText(textRenderer, tab, x + 120, y + 43, c.text, true);
        if (tab.equals("Combat")) {
            drawToggle(ctx, "Particles", c.particles, 0);
            drawToggle(ctx, "Hit Visuals", c.hitVisuals, 1);
            drawToggle(ctx, "Kill Effects", c.killEffects, 2);
            drawToggle(ctx, "Totem Visuals", c.totemVisuals, 3);
            ctx.drawText(textRenderer, "Kill skin: " + c.killSkinMode, x + 120, y + 166, c.muted, false);
            ctx.drawText(textRenderer, "Animation: " + c.killAnimation, x + 120, y + 181, c.muted, false);
        } else if (tab.equals("World")) {
            drawToggle(ctx, "Trail Effects", c.trailEffects, 0);
            drawToggle(ctx, "Enchant Visuals", c.enchantVisuals, 1);
        } else if (tab.equals("Player")) {
            ctx.drawText(textRenderer, "Client-side visual settings", x + 120, y + 72, c.muted, false);
            ctx.drawText(textRenderer, "More options will be added here.", x + 120, y + 88, c.muted, false);
        } else {
            ctx.drawText(textRenderer, "Accent: " + hex(c.accent), x + 120, y + 72, c.text, false);
            ctx.drawText(textRenderer, "Background: " + hex(c.background), x + 120, y + 91, c.text, false);
            ctx.drawText(textRenderer, "Scale: " + c.scale + "%", x + 120, y + 110, c.text, false);
            ctx.drawText(textRenderer, "Click accent/background to cycle colors.", x + 120, y + 137, c.muted, false);
        }
        ctx.drawText(textRenderer, "Right Shift  |  Click options  |  ESC to close", x + 12, y + h - 15, c.muted, false);
        super.render(ctx, mouseX, mouseY, delta);
    }

    private void drawToggle(DrawContext ctx, String label, boolean enabled, int index) {
        int yy = y + 65 + index * 25;
        ctx.drawText(textRenderer, label, x + 120, yy + 5, c.text, false);
        int color = enabled ? c.accent : c.border;
        ctx.fill(x + 270, yy, x + 310, yy + 16, color);
        ctx.drawText(textRenderer, enabled ? "ON" : "OFF", x + 279, yy + 4, 0xFFFFFFFF, true);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) return super.mouseClicked(mouseX, mouseY, button);
        int tx = (int) mouseX, ty = (int) mouseY;
        for (int i = 0; i < 4; i++) {
            int yy = y + 42 + i * 27;
            if (inside(tx, ty, x + 10, yy, x + 104, yy + 22)) {
                tab = new String[]{"Combat", "World", "Player", "Themes"}[i];
                return true;
            }
        }
        if (tab.equals("Combat")) {
            for (int i = 0; i < 4; i++) {
                int yy = y + 65 + i * 25;
                if (inside(tx, ty, x + 115, yy, x + 315, yy + 18)) {
                    switch (i) {
                        case 0 -> c.particles = !c.particles;
                        case 1 -> c.hitVisuals = !c.hitVisuals;
                        case 2 -> c.killEffects = !c.killEffects;
                        case 3 -> c.totemVisuals = !c.totemVisuals;
                    }
                    VisualConfig.save();
                    return true;
                }
            }
            if (inside(tx, ty, x + 115, y + 160, x + 320, y + 178)) {
                c.killSkinMode = c.killSkinMode.equals("Victim Skin") ? "Random Skin" : "Victim Skin";
                VisualConfig.save();
                return true;
            }
            if (inside(tx, ty, x + 115, y + 178, x + 320, y + 196)) {
                c.killAnimation = switch (c.killAnimation) {
                    case "Fade" -> "Particles";
                    case "Particles" -> "Fade + Particles";
                    default -> "Fade";
                };
                VisualConfig.save();
                return true;
            }
        } else if (tab.equals("World")) {
            if (inside(tx, ty, x + 115, y + 65, x + 315, y + 83)) c.trailEffects = !c.trailEffects;
            if (inside(tx, ty, x + 115, y + 90, x + 315, y + 108)) c.enchantVisuals = !c.enchantVisuals;
            VisualConfig.save();
            return true;
        } else if (tab.equals("Themes")) {
            if (inside(tx, ty, x + 115, y + 65, x + 320, y + 85)) c.accent = c.accent == 0xFF9B5CFF ? 0xFF36A9FF : 0xFF9B5CFF;
            else if (inside(tx, ty, x + 115, y + 85, x + 320, y + 105)) c.background = c.background == 0xE9101018 ? 0xE91A1010 : 0xE9101018;
            VisualConfig.save();
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    private boolean inside(int mx, int my, int x1, int y1, int x2, int y2) {
        return mx >= x1 && mx <= x2 && my >= y1 && my <= y2;
    }
    private String hex(int color) { return String.format("#%06X", color & 0xFFFFFF); }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
            VisualConfig.save();
            close();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public void close() {
        VisualConfig.save();
        if (client != null) client.setScreen(null);
    }

    @Override
    public boolean shouldPause() { return false; }
}
