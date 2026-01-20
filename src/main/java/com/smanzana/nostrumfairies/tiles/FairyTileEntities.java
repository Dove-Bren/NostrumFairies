package com.smanzana.nostrumfairies.tiles;

import com.smanzana.nostrumfairies.NostrumFairies;
import com.smanzana.nostrumfairies.blocks.FairyBlocks;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class FairyTileEntities {

	private static final String ID_BufferChestTileEntity = "buffer_chest";
	private static final String ID_BuildingBlockTileEntity = "building_block";
	private static final String ID_CraftingBlockDwarfTileEntity = "crafting_dwarf";
	private static final String ID_CraftingBlockElfTileEntity = "crafting_elf";
	private static final String ID_CraftingBlockGnomeTileEntity = "crafting_gnome";
	private static final String ID_FarmingBlockTileEntity = "farming_block";
	private static final String ID_GatheringBlockTileEntity = "gathering_block";
	private static final String ID_HomeBlockTileEntity = "home_block";
	private static final String ID_InputChestTileEntity = "input_chest";
	private static final String ID_LogisticsSensorTileEntity = "logistics_sensor";
	private static final String ID_MiningBlockTileEntity = "mining_block";
	private static final String ID_OutputChestTileEntity = "output_chest";
	private static final String ID_OutputPanelTileEntity = "output_panel";
	private static final String ID_PylonTileEntity = "pylon";
	private static final String ID_ReinforcedDiamondChestTileEntity = "reinforced_diamond";
	private static final String ID_ReinforcedGoldChestTileEntity = "reinforced_gold";
	private static final String ID_ReinforcedIronChestTileEntity = "reinforced_iron";
	private static final String ID_StorageChestTileEntity = "storage_chest";
	private static final String ID_StorageMonitorTileEntity = "storage_monitor";
	private static final String ID_TemplateBlockTileEntity = "template_block";
	private static final String ID_WoodcuttingBlockTileEntity = "woodcutting_block";
	
	public static final DeferredRegister<BlockEntityType<?>> BLOCKENTITIES = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, NostrumFairies.MODID);
	
	public static final RegistryObject<BlockEntityType<BufferChestTileEntity>> BufferChestTileEntityType = BLOCKENTITIES.register(ID_BufferChestTileEntity, () -> BlockEntityType.Builder.of(BufferChestTileEntity::new, FairyBlocks.bufferChest.get()).build(null));
	public static final RegistryObject<BlockEntityType<BuildingBlockTileEntity>> BuildingBlockTileEntityType = BLOCKENTITIES.register(ID_BuildingBlockTileEntity, () -> BlockEntityType.Builder.of(BuildingBlockTileEntity::new, FairyBlocks.buildingBlock.get()).build(null));
	public static final RegistryObject<BlockEntityType<CraftingBlockDwarfTileEntity>> CraftingBlockDwarfTileEntityType = BLOCKENTITIES.register(ID_CraftingBlockDwarfTileEntity, () -> BlockEntityType.Builder.of(CraftingBlockDwarfTileEntity::new, FairyBlocks.dwarfCraftingBlock.get()).build(null));
	public static final RegistryObject<BlockEntityType<CraftingBlockElfTileEntity>> CraftingBlockElfTileEntityType = BLOCKENTITIES.register(ID_CraftingBlockElfTileEntity, () -> BlockEntityType.Builder.of(CraftingBlockElfTileEntity::new, FairyBlocks.elfCraftingBlock.get()).build(null));
	public static final RegistryObject<BlockEntityType<CraftingBlockGnomeTileEntity>> CraftingBlockGnomeTileEntityType = BLOCKENTITIES.register(ID_CraftingBlockGnomeTileEntity, () -> BlockEntityType.Builder.of(CraftingBlockGnomeTileEntity::new, FairyBlocks.gnomeCraftingBlock.get()).build(null));
	public static final RegistryObject<BlockEntityType<FarmingBlockTileEntity>> FarmingBlockTileEntityType = BLOCKENTITIES.register(ID_FarmingBlockTileEntity, () -> BlockEntityType.Builder.of(FarmingBlockTileEntity::new, FairyBlocks.farmingBlock.get()).build(null));
	public static final RegistryObject<BlockEntityType<GatheringBlockTileEntity>> GatheringBlockTileEntityType = BLOCKENTITIES.register(ID_GatheringBlockTileEntity, () -> BlockEntityType.Builder.of(GatheringBlockTileEntity::new, FairyBlocks.gatheringBlock.get()).build(null));
	public static final RegistryObject<BlockEntityType<HomeBlockTileEntity>> HomeBlockTileEntityType = BLOCKENTITIES.register(ID_HomeBlockTileEntity, () -> BlockEntityType.Builder.of(HomeBlockTileEntity::new, FairyBlocks.dwarfHome.get(), FairyBlocks.elfHome.get(), FairyBlocks.fairyHome.get(), FairyBlocks.gnomeHome.get()).build(null));
	public static final RegistryObject<BlockEntityType<InputChestTileEntity>> InputChestTileEntityType = BLOCKENTITIES.register(ID_InputChestTileEntity, () -> BlockEntityType.Builder.of(InputChestTileEntity::new, FairyBlocks.inputChest.get()).build(null));
	public static final RegistryObject<BlockEntityType<LogisticsSensorTileEntity>> LogisticsSensorTileEntityType = BLOCKENTITIES.register(ID_LogisticsSensorTileEntity, () -> BlockEntityType.Builder.of(LogisticsSensorTileEntity::new, FairyBlocks.logisticsSensor.get()).build(null));
	public static final RegistryObject<BlockEntityType<MiningBlockTileEntity>> MiningBlockTileEntityType = BLOCKENTITIES.register(ID_MiningBlockTileEntity, () -> BlockEntityType.Builder.of(MiningBlockTileEntity::new, FairyBlocks.miningBlock.get()).build(null));
	public static final RegistryObject<BlockEntityType<OutputChestTileEntity>> OutputChestTileEntityType = BLOCKENTITIES.register(ID_OutputChestTileEntity, () -> BlockEntityType.Builder.of(OutputChestTileEntity::new, FairyBlocks.outputChest.get()).build(null));
	public static final RegistryObject<BlockEntityType<OutputPanelTileEntity>> OutputPanelTileEntityType = BLOCKENTITIES.register(ID_OutputPanelTileEntity, () -> BlockEntityType.Builder.of(OutputPanelTileEntity::new, FairyBlocks.outputPanel.get()).build(null));
	public static final RegistryObject<BlockEntityType<PylonTileEntity>> PylonTileEntityType = BLOCKENTITIES.register(ID_PylonTileEntity, () -> BlockEntityType.Builder.of(PylonTileEntity::new, FairyBlocks.logisticsPylon.get()).build(null));
	public static final RegistryObject<BlockEntityType<ReinforcedDiamondChestTileEntity>> ReinforcedDiamondChestTileEntityType = BLOCKENTITIES.register(ID_ReinforcedDiamondChestTileEntity, () -> BlockEntityType.Builder.of(ReinforcedDiamondChestTileEntity::new, FairyBlocks.reinforcedDiamondChest.get()).build(null));
	public static final RegistryObject<BlockEntityType<ReinforcedGoldChestTileEntity>> ReinforcedGoldChestTileEntityType = BLOCKENTITIES.register(ID_ReinforcedGoldChestTileEntity, () -> BlockEntityType.Builder.of(ReinforcedGoldChestTileEntity::new, FairyBlocks.reinforcedGoldChest.get()).build(null));
	public static final RegistryObject<BlockEntityType<ReinforcedIronChestTileEntity>> ReinforcedIronChestTileEntityType = BLOCKENTITIES.register(ID_ReinforcedIronChestTileEntity, () -> BlockEntityType.Builder.of(ReinforcedIronChestTileEntity::new, FairyBlocks.reinforcedIronChest.get()).build(null));
	public static final RegistryObject<BlockEntityType<StorageChestTileEntity>> StorageChestTileEntityType = BLOCKENTITIES.register(ID_StorageChestTileEntity, () -> BlockEntityType.Builder.of(StorageChestTileEntity::new, FairyBlocks.storageChest.get()).build(null));
	public static final RegistryObject<BlockEntityType<StorageMonitorTileEntity>> StorageMonitorTileEntityType = BLOCKENTITIES.register(ID_StorageMonitorTileEntity, () -> BlockEntityType.Builder.of(StorageMonitorTileEntity::new, FairyBlocks.storageMonitor.get()).build(null));
	public static final RegistryObject<BlockEntityType<TemplateBlockTileEntity>> TemplateBlockTileEntityType = BLOCKENTITIES.register(ID_TemplateBlockTileEntity, () -> BlockEntityType.Builder.of(TemplateBlockTileEntity::new, FairyBlocks.templateBlock.get()).build(null));
	public static final RegistryObject<BlockEntityType<WoodcuttingBlockTileEntity>> WoodcuttingBlockTileEntityType = BLOCKENTITIES.register(ID_WoodcuttingBlockTileEntity, () -> BlockEntityType.Builder.of(WoodcuttingBlockTileEntity::new, FairyBlocks.woodcuttingBlock.get()).build(null));
	
}
