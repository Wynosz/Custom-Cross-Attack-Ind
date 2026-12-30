package pl.wynos.customizer;

import net.minecraft.client.gui.DrawContext;

public final class Compat {
    public static void push(DrawContext c, float x, float y, float s) {
        c.getMatrices().pushMatrix();
        c.getMatrices().translate(x, y);
        c.getMatrices().scale(s, s);
    }
    public static void pop(DrawContext c) { c.getMatrices().popMatrix(); }
}
