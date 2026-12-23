package uz.olov;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class ClickGui extends Screen {
    private static final int W = 140, H = 20;

    public ClickGui() { super(Text.literal("OlovUz")); }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        int x = width / 2 - W / 2, y = height / 2 - 70;
        ctx.fillGradient(x, y - H, x + W, y, 0xFFFF9500, 0xFFD62800);
        ctx.drawCenteredTextWithShadow(textRenderer, "OlovUz Client", width / 2, y - 14, 0xFFFFFFFF);
        for (Module m : Module.values()) {
            boolean hover = mouseX >= x && mouseX < x + W && mouseY >= y && mouseY < y + H;
            ctx.fill(x, y, x + W, y + H, hover ? 0xF03A1500 : 0xE0150800);
            if (m.on) ctx.fill(x, y, x + 3, y + H, 0xFFFF6A00);
            ctx.drawTextWithShadow(textRenderer, m.title, x + 9, y + 6, m.on ? 0xFFFFB347 : 0xFF888888);
            y += H;
        }
    }

    @Override
    public boolean mouseClicked(double mx, double my, int button) {
        int x = width / 2 - W / 2, y = height / 2 - 70;
        for (Module m : Module.values()) {
            if (button == 0 && mx >= x && mx < x + W && my >= y && my < y + H) {
                m.on = !m.on;
                return true;
            }
            y += H;
        }
        return false;
    }

    @Override
    public boolean shouldPause() { return false; }
}
