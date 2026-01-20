package com.smanzana.nostrumfairies.init;

import com.smanzana.nostrumfairies.NostrumFairies;
import com.smanzana.nostrumfairies.blocks.FairyBlocks;
import com.smanzana.nostrumfairies.client.gui.FairyContainers;
import com.smanzana.nostrumfairies.client.gui.OverlayRenderer;
import com.smanzana.nostrumfairies.client.gui.container.BufferChestGui;
import com.smanzana.nostrumfairies.client.gui.container.BuildingBlockGui;
import com.smanzana.nostrumfairies.client.gui.container.CraftingStationGui;
import com.smanzana.nostrumfairies.client.gui.container.CraftingStationSmallGui;
import com.smanzana.nostrumfairies.client.gui.container.FairyScreenGui;
import com.smanzana.nostrumfairies.client.gui.container.HomeBlockGui;
import com.smanzana.nostrumfairies.client.gui.container.InputChestGui;
import com.smanzana.nostrumfairies.client.gui.container.LogisticsSensorGui;
import com.smanzana.nostrumfairies.client.gui.container.OutputChestGui;
import com.smanzana.nostrumfairies.client.gui.container.OutputPanelGui;
import com.smanzana.nostrumfairies.client.gui.container.StorageChestGui;
import com.smanzana.nostrumfairies.client.gui.container.TemplateWandGui;
import com.smanzana.nostrumfairies.client.render.entity.RenderDwarfBuilder;
import com.smanzana.nostrumfairies.client.render.entity.RenderDwarfCrafter;
import com.smanzana.nostrumfairies.client.render.entity.RenderElf;
import com.smanzana.nostrumfairies.client.render.entity.RenderElfArcher;
import com.smanzana.nostrumfairies.client.render.entity.RenderElfCrafter;
import com.smanzana.nostrumfairies.client.render.entity.RenderFairy;
import com.smanzana.nostrumfairies.client.render.entity.RenderGnome;
import com.smanzana.nostrumfairies.client.render.entity.RenderMiningDwarf;
import com.smanzana.nostrumfairies.client.render.entity.RenderShadowFey;
import com.smanzana.nostrumfairies.client.render.entity.RenderTestFairy;
import com.smanzana.nostrumfairies.client.render.tile.BufferChestRenderer;
import com.smanzana.nostrumfairies.client.render.tile.BuildingBlockRenderer;
import com.smanzana.nostrumfairies.client.render.tile.CraftingBlockDwarfRenderer;
import com.smanzana.nostrumfairies.client.render.tile.CraftingBlockElfRenderer;
import com.smanzana.nostrumfairies.client.render.tile.CraftingBlockGnomeRenderer;
import com.smanzana.nostrumfairies.client.render.tile.FarmingBlockRenderer;
import com.smanzana.nostrumfairies.client.render.tile.GatheringBlockRenderer;
import com.smanzana.nostrumfairies.client.render.tile.InputChestRenderer;
import com.smanzana.nostrumfairies.client.render.tile.LogisticsSensorRenderer;
import com.smanzana.nostrumfairies.client.render.tile.MiningBlockRenderer;
import com.smanzana.nostrumfairies.client.render.tile.OutputChestRenderer;
import com.smanzana.nostrumfairies.client.render.tile.PylonRenderer;
import com.smanzana.nostrumfairies.client.render.tile.StorageChestRenderer;
import com.smanzana.nostrumfairies.client.render.tile.StorageMonitorRenderer;
import com.smanzana.nostrumfairies.client.render.tile.TemplateBlockRenderer;
import com.smanzana.nostrumfairies.client.render.tile.TileEntityLogisticsRenderer;
import com.smanzana.nostrumfairies.client.render.tile.WoodcuttingBlockRenderer;
import com.smanzana.nostrumfairies.entity.FairyEntities;
import com.smanzana.nostrumfairies.input.FairyKeyBindings;
import com.smanzana.nostrumfairies.items.FairyItems;
import com.smanzana.nostrumfairies.items.FeySoulStone;
import com.smanzana.nostrumfairies.items.SoulJar;
import com.smanzana.nostrumfairies.items.TemplateWand;
import com.smanzana.nostrumfairies.tiles.FairyTileEntities;
import com.smanzana.nostrumfairies.tiles.ReinforcedDiamondChestTileEntity;
import com.smanzana.nostrumfairies.tiles.ReinforcedGoldChestTileEntity;
import com.smanzana.nostrumfairies.tiles.ReinforcedIronChestTileEntity;

import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.TippableArrowRenderer;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

/**
 * Client handler for MOD bus events.
 * MOD bus is not game event bus.
 * @author Skyler
 *
 */
@Mod.EventBusSubscriber(modid = NostrumFairies.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value=Dist.CLIENT)
public class ClientInit {
	
	protected static OverlayRenderer overlayRenderer;

	@SubscribeEvent
	public static void clientSetup(FMLClientSetupEvent event) {
		MenuScreens.register(FairyContainers.BufferChest.get(), BufferChestGui.BufferChestGuiContainer::new);
		MenuScreens.register(FairyContainers.BuildingBlock.get(), BuildingBlockGui.BuildingBlockGuiContainer::new);
		MenuScreens.register(FairyContainers.CraftingStation.get(), CraftingStationGui.CraftingStationGuiContainer::new);
		MenuScreens.register(FairyContainers.CraftingStationSmall.get(), CraftingStationSmallGui.CraftingStationSmallGuiContainer::new);
		MenuScreens.register(FairyContainers.FairyScreen.get(), FairyScreenGui.FairyScreenGuiContainer::new);
		MenuScreens.register(FairyContainers.HomeBlock.get(), HomeBlockGui.HomeBlockGuiContainer::new);
		MenuScreens.register(FairyContainers.InputChest.get(), InputChestGui.InputChestGuiContainer::new);
		MenuScreens.register(FairyContainers.LogisticsSensor.get(), LogisticsSensorGui.LogisticsSensorGuiContainer::new);
		MenuScreens.register(FairyContainers.OutputChest.get(), OutputChestGui.OutputChestGuiContainer::new);
		MenuScreens.register(FairyContainers.OutputPanel.get(), OutputPanelGui.OutputPanelGuiContainer::new);
		MenuScreens.register(FairyContainers.StorageChest.get(), StorageChestGui.StorageChestGuiContainer::new);
		MenuScreens.register(FairyContainers.TemplateWand.get(), TemplateWandGui.TemplateWandGuiContainer::new);
		
		registerBlockRenderLayer();
		
		event.enqueueWork(ClientInit::registerItemModelProperties);

		overlayRenderer = new OverlayRenderer();
	}
	
	@SubscribeEvent
	public static final void registerKeyBindings(RegisterKeyMappingsEvent event) {
		event.register(FairyKeyBindings.bindingScroll);
		event.register(FairyKeyBindings.bindingWandModeBackward);
		event.register(FairyKeyBindings.bindingWandModeForward);
	}
	
	private static final void registerItemModelProperties() {
		ItemProperties.register(FairyItems.soulGem.get(), NostrumFairies.Loc("filled"), FeySoulStone::ModelFilled);
		ItemProperties.register(FairyItems.soulGem.get(), NostrumFairies.Loc("type_idx"), FeySoulStone::ModelType);
		ItemProperties.register(FairyItems.soulGael.get(), NostrumFairies.Loc("filled"), FeySoulStone::ModelFilled);
		ItemProperties.register(FairyItems.soulGael.get(), NostrumFairies.Loc("type_idx"), FeySoulStone::ModelType);
		ItemProperties.register(FairyItems.soulJar.get(), NostrumFairies.Loc("filled"), SoulJar::ModelFilled);
		ItemProperties.register(FairyItems.templateWand.get(), NostrumFairies.Loc("mode"), TemplateWand::ModelMode);
	}
	
	private static final void registerBlockRenderLayer() {
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.bufferChest.get(), RenderType.solid());
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.buildingBlock.get(), RenderType.cutout());
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.dwarfCraftingBlock.get(), RenderType.cutout());
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.elfCraftingBlock.get(), RenderType.cutout());
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.gnomeCraftingBlock.get(), RenderType.cutout());
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.farmingBlock.get(), RenderType.cutout());
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.feyBush.get(), RenderType.cutout());
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.dwarfHome.get(), RenderType.solid());
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.elfHome.get(), RenderType.solid());
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.fairyHome.get(), RenderType.solid());
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.gnomeHome.get(), RenderType.solid());
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.gatheringBlock.get(), RenderType.cutout());
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.inputChest.get(), RenderType.solid());
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.logisticsPylon.get(), RenderType.cutout());
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.logisticsSensor.get(), RenderType.cutout());
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.magicLightUnlit.get(), RenderType.cutout());
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.magicLightDim.get(), RenderType.cutout());
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.magicLightMedium.get(), RenderType.cutout());
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.magicLightBright.get(), RenderType.cutout());
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.miningBlock.get(), RenderType.cutout());
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.outputChest.get(), RenderType.solid());
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.outputPanel.get(), RenderType.cutout());
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.storageChest.get(), RenderType.solid());
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.reinforcedIronChest.get(), RenderType.solid());
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.reinforcedGoldChest.get(), RenderType.solid());
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.reinforcedDiamondChest.get(), RenderType.solid());
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.storageMonitor.get(), RenderType.cutout());
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.templateBlock.get(), (l) -> true);
		ItemBlockRenderTypes.setRenderLayer(FairyBlocks.woodcuttingBlock.get(), RenderType.cutout());
	}
	
	@SubscribeEvent
	public static final void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(FairyEntities.TestFairy.get(), (manager) -> new RenderTestFairy(manager, 1.0f));
		event.registerEntityRenderer(FairyEntities.Fairy.get(), (manager) -> new RenderFairy(manager, .25f));
		event.registerEntityRenderer(FairyEntities.PersonalFairy.get(), (manager) -> new RenderFairy(manager, .25f));
		event.registerEntityRenderer(FairyEntities.Dwarf.get(), (manager) -> new RenderMiningDwarf(manager, .25f));
		event.registerEntityRenderer(FairyEntities.Elf.get(), (manager) -> new RenderElf<>(manager, 1.0f));
		event.registerEntityRenderer(FairyEntities.Gnome.get(), (manager) -> new RenderGnome(manager, .25f));
		event.registerEntityRenderer(FairyEntities.ElfArcher.get(), (manager) -> new RenderElfArcher(manager, .25f));
		event.registerEntityRenderer(FairyEntities.ShadowFey.get(), (manager) -> new RenderShadowFey(manager, .25f));
		event.registerEntityRenderer(FairyEntities.ElfCrafter.get(), (manager) -> new RenderElfCrafter(manager, .25f));
		event.registerEntityRenderer(FairyEntities.DwarfCrafter.get(), (manager) -> new RenderDwarfCrafter(manager, .25f));
		event.registerEntityRenderer(FairyEntities.DwarfBuilder.get(), (manager) -> new RenderDwarfBuilder(manager, .25f));
		event.registerEntityRenderer(FairyEntities.GnomeCrafter.get(), (manager) -> new RenderGnome(manager, .25f));
		event.registerEntityRenderer(FairyEntities.GnomeCollector.get(), (manager) -> new RenderGnome(manager, .25f));
		event.registerEntityRenderer(FairyEntities.ArrowEx.get(), (manager) -> new TippableArrowRenderer(manager));
	}
	
	@SubscribeEvent
	public static final void registerTileEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerBlockEntityRenderer(FairyTileEntities.StorageMonitorTileEntityType.get(), StorageMonitorRenderer::new);
		event.registerBlockEntityRenderer(FairyTileEntities.StorageChestTileEntityType.get(), StorageChestRenderer::new);
		event.registerBlockEntityRenderer(FairyTileEntities.BufferChestTileEntityType.get(), BufferChestRenderer::new);
		event.registerBlockEntityRenderer(FairyTileEntities.OutputChestTileEntityType.get(), OutputChestRenderer::new);
		event.registerBlockEntityRenderer(FairyTileEntities.InputChestTileEntityType.get(), InputChestRenderer::new);
		event.registerBlockEntityRenderer(FairyTileEntities.GatheringBlockTileEntityType.get(), GatheringBlockRenderer::new);
		event.registerBlockEntityRenderer(FairyTileEntities.FarmingBlockTileEntityType.get(), FarmingBlockRenderer::new);
		event.registerBlockEntityRenderer(FairyTileEntities.PylonTileEntityType.get(), PylonRenderer::new);
		event.registerBlockEntityRenderer(FairyTileEntities.WoodcuttingBlockTileEntityType.get(), WoodcuttingBlockRenderer::new);
		event.registerBlockEntityRenderer(FairyTileEntities.MiningBlockTileEntityType.get(), MiningBlockRenderer::new);
		event.registerBlockEntityRenderer(FairyTileEntities.BuildingBlockTileEntityType.get(), BuildingBlockRenderer::new);
		//StaticTESRRenderer.instance.registerRender(FairyTileEntities.TemplateBlockTileEntityType.get(), TemplateBlockRenderer::new);
		event.registerBlockEntityRenderer(FairyTileEntities.TemplateBlockTileEntityType.get(), TemplateBlockRenderer::new);
		event.registerBlockEntityRenderer(FairyTileEntities.CraftingBlockDwarfTileEntityType.get(), CraftingBlockDwarfRenderer::new);
		event.registerBlockEntityRenderer(FairyTileEntities.CraftingBlockElfTileEntityType.get(), CraftingBlockElfRenderer::new);
		event.registerBlockEntityRenderer(FairyTileEntities.CraftingBlockGnomeTileEntityType.get(), CraftingBlockGnomeRenderer::new);
		event.registerBlockEntityRenderer(FairyTileEntities.LogisticsSensorTileEntityType.get(), LogisticsSensorRenderer::new);
		event.registerBlockEntityRenderer(FairyTileEntities.ReinforcedIronChestTileEntityType.get(), (manager) -> new TileEntityLogisticsRenderer<ReinforcedIronChestTileEntity>(manager) {});
		event.registerBlockEntityRenderer(FairyTileEntities.ReinforcedGoldChestTileEntityType.get(), (manager) -> new TileEntityLogisticsRenderer<ReinforcedGoldChestTileEntity>(manager) {});
		event.registerBlockEntityRenderer(FairyTileEntities.ReinforcedDiamondChestTileEntityType.get(), (manager) -> new TileEntityLogisticsRenderer<ReinforcedDiamondChestTileEntity>(manager) {});
	}
}
