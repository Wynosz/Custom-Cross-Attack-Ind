package pl.wynos.customizer;

import net.minecraft.client.gui.DrawContext;

public final class Compat {
    public static void push(DrawContext c, float x, float y, float s) {
        c.getMatrices().push();
        c.getMatrices().translate(x, y, 0);
        c.getMatrices().scale(s, s, 1);
    }
    public static void pop(DrawContext c) { c.getMatrices().pop(); }
}
