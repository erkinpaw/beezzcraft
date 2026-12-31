package land.beezz.craft.mixin;

import land.beezz.craft.BeezzCraft;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** No item tooltip of the slot under the wheel: the wheel shows its own. Slots are widgets since 26.4. */
@Mixin(SlotWidget.class)
public abstract class SlotTooltipMixin {
    @Inject(method = "extractTooltipForNextRenderPass", at = @At("HEAD"), cancellable = true)
    private void beezzcraft$noSlotTooltip(GuiGraphicsExtractor g, CallbackInfo ci) {
        if (BeezzCraft.wheelOpenOn(BeezzCraft.screen(Minecraft.getInstance()))) ci.cancel();
    }
}
