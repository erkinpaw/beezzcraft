package land.beezz.craft;

import java.util.function.Consumer;

import land.beezz.craft.mixin.AbstractContainerScreenAccessor;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.inventory.Slot;

/** The calls that differ between game versions; this file is for 26.4 and later (build.gradle picks the folder). */
final class Compat {
    private Compat() {}

    static void blit(GuiGraphicsExtractor g, Identifier tex, int x, int y, float u, float v, int w, int h, int rw, int rh, int tw, int th, int color) {
        g.blit(GuiPipeline.TEXTURED, tex, x, y, u, v, w, h, rw, rh, tw, th, color);
    }

    static void hud(Identifier id, Consumer<GuiGraphicsExtractor> draw) {
        HudElementRegistry.addLast(id, g -> draw.accept(g));
    }

    static SimpleSoundInstance sound(Holder<SoundEvent> sound, float pitch) {
        return SimpleSoundInstance.forUI(sound, pitch, 0.25f);
    }

    /** The slot under the mouse: wheel key + right click on it opens the wheel. */
    static Slot hoveredSlot(AbstractContainerScreen<?> screen) {
        SlotWidget w = ((AbstractContainerScreenAccessor) screen).beezzcraft$hoveredSlot();
        return w == null ? null : w.slot();
    }
}
