package com.anthonyhilyard.itemborders.neoforge.mixin;

import com.anthonyhilyard.itemborders.ItemBorders;

import com.anthonyhilyard.itemborders.config.ItemBordersConfig;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.gui.components.inventory.SlotWidget;

@Mixin(SlotWidget.class)
public class SlotWidgetMixin
{
	// Renders under the item.
	@Inject(method = "extractWidgetRenderState", at = @At(value = "INVOKE",
			target = "Lnet/minecraft/client/gui/components/inventory/SlotWidget;extractSlotHighlight(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/resources/Identifier;)V", ordinal = 0, shift = Shift.AFTER))
	public void renderSlotBackground(GuiGraphicsExtractor graphics, CallbackInfo ci)
	{
		if (!ItemBordersConfig.getInstance().overItems.get())
		{
			ItemBorders.renderBorder(graphics, (SlotWidget)(Object)this);
			graphics.nextStratum();
		}
	}

	// Renders over the item.
	@Inject(method = "extractWidgetRenderState", at = @At(value = "INVOKE",
			target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;itemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V", shift = Shift.AFTER))
	public void renderSlotForeground(GuiGraphicsExtractor graphics, CallbackInfo ci)
	{
		if (ItemBordersConfig.getInstance().overItems.get())
		{
			graphics.nextStratum();
			ItemBorders.renderBorder(graphics, (SlotWidget)(Object)this);
		}
	}
}
