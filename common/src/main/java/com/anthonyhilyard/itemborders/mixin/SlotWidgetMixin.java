package com.anthonyhilyard.itemborders.mixin;

import com.anthonyhilyard.itemborders.ItemBorders;
import com.anthonyhilyard.itemborders.config.ItemBordersConfig;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(SlotWidget.class)
public class SlotWidgetMixin
{
	// Capture the widget's screen coordinates and displayed stack, including quick-craft previews.
	@Inject(method = "extractWidgetRenderState", locals = LocalCapture.CAPTURE_FAILHARD,
			at = @At(value = "INVOKE", target = "Lnet/minecraft/world/inventory/Slot;isFake()Z"))
	private void renderSlotBackground(GuiGraphicsExtractor graphics, CallbackInfo ci, int x, int y, ItemStack item)
	{
		if (!item.isEmpty() && !ItemBordersConfig.getInstance().overItems.get())
		{
			ItemBorders.renderSlotBorder(graphics, item, x, y);
			graphics.nextStratum();
		}
	}

	@Inject(method = "extractWidgetRenderState", locals = LocalCapture.CAPTURE_FAILHARD,
			at = @At(value = "INVOKE", shift = At.Shift.AFTER,
					target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;itemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V"))
	private void renderSlotForeground(GuiGraphicsExtractor graphics, CallbackInfo ci, int x, int y, ItemStack item)
	{
		if (!item.isEmpty() && ItemBordersConfig.getInstance().overItems.get())
		{
			graphics.nextStratum();
			ItemBorders.renderSlotBorder(graphics, item, x, y);
		}
	}
}
