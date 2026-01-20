package com.smanzana.nostrumfairies.blocks;

import java.util.function.Supplier;

import com.smanzana.nostrumfairies.NostrumFairies;
import com.smanzana.nostrumfairies.blocks.MagicLight.Brightness;
import com.smanzana.nostrumfairies.entity.ResidentType;
import com.smanzana.nostrumfairies.items.FairyItems;
import com.smanzana.nostrummagica.loretag.ILoreTagged;
import com.smanzana.nostrummagica.loretag.LoreRegistry;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class FairyBlocks {
	
	public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, NostrumFairies.MODID);
	public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, NostrumFairies.MODID);

	public static final RegistryObject<BufferLogisticsChest> bufferChest = registerBlockItem(BufferLogisticsChest.ID, () -> new BufferLogisticsChest());
	public static final RegistryObject<BuildingBlock> buildingBlock = registerBlockItem(BuildingBlock.ID, () -> new BuildingBlock());
	public static final RegistryObject<CraftingBlockDwarf> dwarfCraftingBlock = registerBlockItem(CraftingBlockDwarf.ID, () -> new CraftingBlockDwarf());
	public static final RegistryObject<CraftingBlockElf> elfCraftingBlock = registerBlockItem(CraftingBlockElf.ID, () -> new CraftingBlockElf());
	public static final RegistryObject<CraftingBlockGnome> gnomeCraftingBlock = registerBlockItem(CraftingBlockGnome.ID, () -> new CraftingBlockGnome());
	public static final RegistryObject<FarmingBlock> farmingBlock = registerBlockItem(FarmingBlock.ID, () -> new FarmingBlock());
	public static final RegistryObject<FeyBush> feyBush = registerBlockItem(FeyBush.ID, () -> new FeyBush(), () -> new BlockItem(FairyBlocks.feyBush.get(), FairyItems.PropBase()) {
		@Override
		public InteractionResult interactLivingEntity(ItemStack stack, Player playerIn, LivingEntity target, InteractionHand hand) {
			return feyBush.get().getEntityInteraction(stack, playerIn, target, hand);
		}
	});
	public static final RegistryObject<FeyHomeBlock> dwarfHome = registerBlockItem(FeyHomeBlock.ID_DWARF, () -> new FeyHomeBlock(ResidentType.DWARF));
	public static final RegistryObject<FeyHomeBlock> elfHome = registerBlockItem(FeyHomeBlock.ID_ELF, () -> new FeyHomeBlock(ResidentType.ELF));
	public static final RegistryObject<FeyHomeBlock> fairyHome = registerBlockItem(FeyHomeBlock.ID_FAIRY, () -> new FeyHomeBlock(ResidentType.FAIRY));
	public static final RegistryObject<FeyHomeBlock> gnomeHome = registerBlockItem(FeyHomeBlock.ID_GNOME, () -> new FeyHomeBlock(ResidentType.GNOME));
	public static final RegistryObject<GatheringBlock> gatheringBlock = registerBlockItem(GatheringBlock.ID, () -> new GatheringBlock());
	public static final RegistryObject<InputLogisticsChest> inputChest = registerBlockItem(InputLogisticsChest.ID, () -> new InputLogisticsChest());
	public static final RegistryObject<LogisticsPylon> logisticsPylon = registerBlockItem(LogisticsPylon.ID, () -> new LogisticsPylon());
	public static final RegistryObject<LogisticsSensorBlock> logisticsSensor = registerBlockItem(LogisticsSensorBlock.ID, () -> new LogisticsSensorBlock());
	public static final RegistryObject<MagicLight> magicLightBright = registerBlockItem(MagicLight.ID_BRIGHT, () -> new MagicLight(Brightness.BRIGHT));
	public static final RegistryObject<MagicLight> magicLightMedium = registerBlockItem(MagicLight.ID_MEDIUM, () -> new MagicLight(Brightness.MEDIUM));
	public static final RegistryObject<MagicLight> magicLightDim = registerBlockItem(MagicLight.ID_DIM, () -> new MagicLight(Brightness.DIM));
	public static final RegistryObject<MagicLight> magicLightUnlit = registerBlockItem(MagicLight.ID_UNLIT, () -> new MagicLight(Brightness.UNLIT));
	public static final RegistryObject<MiningBlock> miningBlock = registerBlockItem(MiningBlock.ID, () -> new MiningBlock());
	public static final RegistryObject<OutputLogisticsChest> outputChest = registerBlockItem(OutputLogisticsChest.ID, () -> new OutputLogisticsChest());
	public static final RegistryObject<OutputLogisticsPanel> outputPanel = registerBlockItem(OutputLogisticsPanel.ID, () -> new OutputLogisticsPanel());
	public static final RegistryObject<ReinforcedStorageLogisticsChest> reinforcedIronChest = registerBlockItem(ReinforcedStorageLogisticsChest.ID_IRON, () -> new ReinforcedStorageLogisticsChest(ReinforcedStorageLogisticsChest.Type.IRON));
	public static final RegistryObject<ReinforcedStorageLogisticsChest> reinforcedGoldChest = registerBlockItem(ReinforcedStorageLogisticsChest.ID_GOLD, () -> new ReinforcedStorageLogisticsChest(ReinforcedStorageLogisticsChest.Type.GOLD));
	public static final RegistryObject<ReinforcedStorageLogisticsChest> reinforcedDiamondChest = registerBlockItem(ReinforcedStorageLogisticsChest.ID_DIAMOND, () -> new ReinforcedStorageLogisticsChest(ReinforcedStorageLogisticsChest.Type.DIAMOND));
	public static final RegistryObject<StorageLogisticsChest> storageChest = registerBlockItem(StorageLogisticsChest.ID, () -> new StorageLogisticsChest());
	public static final RegistryObject<StorageMonitor> storageMonitor = registerBlockItem(StorageMonitor.ID, () -> new StorageMonitor());
	public static final RegistryObject<TemplateBlock> templateBlock = registerBlock(TemplateBlock.ID, () -> new TemplateBlock());
	public static final RegistryObject<WoodcuttingBlock> woodcuttingBlock = registerBlockItem(WoodcuttingBlock.ID, () -> new WoodcuttingBlock());
	
	protected static <T extends Block> RegistryObject<T> registerBlockItem(String ID, Supplier<T> block) {
		final var blockRegObj = registerBlock(ID, block);
		ITEMS.register(ID, () -> new BlockItem(blockRegObj.get(), FairyItems.PropBase()));
		return blockRegObj;
	}
	
	protected static <T extends Block> RegistryObject<T> registerBlockItem(String ID, Supplier<T> block, Supplier<? extends Item> item) {
		ITEMS.register(ID, item);
		return BLOCKS.register(ID, block);
	}
	
	protected static <T extends Block> RegistryObject<T> registerBlock(String ID, Supplier<T> block) {
		return BLOCKS.register(ID, () -> {
			final var rawBlock = block.get();
			if (rawBlock instanceof ILoreTagged loreTag) {
				LoreRegistry.instance().register(loreTag);
			}
			return rawBlock;
		});
	}
}
