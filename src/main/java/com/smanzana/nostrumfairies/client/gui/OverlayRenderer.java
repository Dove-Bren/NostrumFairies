package com.smanzana.nostrumfairies.client.gui;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.vertex.PoseStack;
import com.smanzana.nostrumfairies.client.render.stesr.StaticTESRRenderer;
import com.smanzana.nostrumfairies.items.TemplateWand;
import com.smanzana.nostrumfairies.items.TemplateWand.WandMode;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.client.gui.overlay.ForgeGui;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class OverlayRenderer {
	
	public OverlayRenderer() {
		MinecraftForge.EVENT_BUS.register(this);
	}
	
	public void registerLayers(RegisterGuiOverlaysEvent event) {
		event.registerAbove(VanillaGuiOverlay.CROSSHAIR.id(), "template_name", this::renderTemplateNameOverlay);
	}
	
	protected boolean shouldDisplayPreview(Player player) {
		for (ItemStack stack : player.getHandSlots()) {
			if (stack.isEmpty() || !(stack.getItem() instanceof TemplateWand)) {
				continue;
			}
			
			if (TemplateWand.GetWandMode(stack) != WandMode.SPAWN) {
				continue;
			}
			
			return true;
		}
		
		return false;
	}
	
	@SubscribeEvent
	public void onRender(RenderLevelStageEvent event) {
		if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_TRIPWIRE_BLOCKS) {
			return;
		}
		final Minecraft mc = Minecraft.getInstance();
		LocalPlayer player = mc.player;
		final PoseStack matrixStackIn = event.getPoseStack();
		
		// Hook into static TESR renderer
		StaticTESRRenderer.instance.render(matrixStackIn, event.getProjectionMatrix(), mc, player, event.getPartialTick());
	}
	
	private void renderTemplateNameOverlay(ForgeGui gui, GuiGraphics graphics, float partialTicks, int width, int height) {
		final Minecraft mc = Minecraft.getInstance();
		LocalPlayer player = mc.player;
		
		if (shouldDisplayPreview(player)) {
			String name = null;
			for (ItemStack held : player.getHandSlots()) {
				if (held.isEmpty() || !(held.getItem() instanceof TemplateWand)) {
					continue;
				}
				
				if (TemplateWand.GetWandMode(held) != WandMode.SPAWN) {
					continue;
				}
				
				ItemStack templateScroll = TemplateWand.GetSelectedTemplate(held);
				if (!templateScroll.isEmpty()) {
					name = templateScroll.getHoverName().getString();
					break;
				}
			}
			
			if (name != null) {
				
				graphics.pose().pushPose();
				graphics.pose().translate(
						((double) width / 2),
						((double) height / 2) + 10,
						0);
				renderCurrentIndex(graphics, name);
				graphics.pose().popPose();
			}
		}
	}
	
	private void renderCurrentIndex(GuiGraphics graphics, String name) {
		if (name == null) {
			return;
		}
		
		Minecraft mc = Minecraft.getInstance();
		
		GlStateManager._disableBlend();
		graphics.pose().pushPose();
		
		graphics.drawCenteredString(mc.font, name, 0, 0, 0xFFFFFFFF);
		
		graphics.pose().popPose();
		GlStateManager._enableBlend();
	}
}
