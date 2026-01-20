package com.smanzana.nostrumfairies.items;

import java.util.function.Supplier;

import com.smanzana.nostrumfairies.NostrumFairies;
import com.smanzana.nostrumfairies.blocks.FairyBlocks;
import com.smanzana.nostrumfairies.inventory.FeySlotType;
import com.smanzana.nostrumfairies.items.FairyGael.FairyGaelType;
import com.smanzana.nostrumfairies.items.FairyInstrument.InstrumentType;
import com.smanzana.nostrumfairies.items.FeySoulStone.SoulStoneType;
import com.smanzana.nostrummagica.item.api.LoreItem;
import com.smanzana.nostrummagica.loretag.ILoreTagged;
import com.smanzana.nostrummagica.loretag.LoreRegistry;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.CreativeModeTabEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(modid = NostrumFairies.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class FairyItems {
	
	protected static final String ID_TEARS = "fey_tears";
	protected static final String ID_ESSENCE = "fey_essence";
	protected static final String ID_ESSENCE_CORRUPTED = "fey_essence_corrupted";
	protected static final String ID_GOLEM_TOKEN = "golem_token";
	protected static final String ID_LOGIC_TOKEN = "logic_token";
	
	public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, NostrumFairies.MODID);

	public static final RegistryObject<FairyGael> attackGael = register(FairyGael.ID_ATTACK, () -> new FairyGael(FairyGaelType.ATTACK));
	public static final RegistryObject<FairyGael> buildGael = register(FairyGael.ID_BUILD, () -> new FairyGael(FairyGaelType.BUILD));
	public static final RegistryObject<FairyGael> logisticsGael = register(FairyGael.ID_LOGISTICS, () -> new FairyGael(FairyGaelType.LOGISTICS));
	public static final RegistryObject<FairyInstrument> fairyFlute = register(FairyInstrument.ID_FLUTE, () -> new FairyInstrument(InstrumentType.FLUTE));
	public static final RegistryObject<FairyInstrument> fairyHarp = register(FairyInstrument.ID_HARP, () -> new FairyInstrument(InstrumentType.HARP));
	public static final RegistryObject<FairyInstrument> fairyOcarina = register(FairyInstrument.ID_OCARINA, () -> new FairyInstrument(InstrumentType.OCARINA));
	public static final RegistryObject<LoreItem> feyTears = register(ID_TEARS, () -> new LoreItem(NostrumFairies.Loc(ID_TEARS), PropBase()));
	public static final RegistryObject<LoreItem> feyEssence = register(ID_ESSENCE, () -> new LoreItem(NostrumFairies.Loc(ID_ESSENCE), PropBase()));
	public static final RegistryObject<LoreItem> feyCorruptedEssence = register(ID_ESSENCE_CORRUPTED, () -> new LoreItem(NostrumFairies.Loc(ID_ESSENCE_CORRUPTED), PropBase()));
	public static final RegistryObject<LoreItem> feyGolemToken = register(ID_GOLEM_TOKEN, () -> new LoreItem(NostrumFairies.Loc(ID_GOLEM_TOKEN), PropBase()));
	public static final RegistryObject<LoreItem> feyLogicToken = register(ID_LOGIC_TOKEN, () -> new LoreItem(NostrumFairies.Loc(ID_LOGIC_TOKEN), PropBase()));
	public static final RegistryObject<FeyBell> feyBell = register(FeyBell.ID, () -> new FeyBell(PropBase()));
	public static final RegistryObject<FeyFlower> feyFlower = register(FeyFlower.ID, () -> new FeyFlower(PropBase()));
	public static final RegistryObject<FeyTablet> feyTablet = register(FeyTablet.ID, () -> new FeyTablet(PropBase()));
	public static final RegistryObject<FeySoulStone> soulGem = register(FeySoulStone.ID_SOUL_GEM, () -> new FeySoulStone(SoulStoneType.GEM));
	public static final RegistryObject<FeySoulStone> soulGael = register(FeySoulStone.ID_SOUL_GAEL, () -> new FeySoulStone(SoulStoneType.GAEL));
	public static final RegistryObject<FeyStone> stoneSpecEmerald = register(FeyStone.ID_SPEC_EMERALD, () -> new FeyStone(FeySlotType.SPECIALIZATION, FeyStoneMaterial.EMERALD));
	public static final RegistryObject<FeyStone> stoneSpecGarnet = register(FeyStone.ID_SPEC_GARNET, () -> new FeyStone(FeySlotType.SPECIALIZATION, FeyStoneMaterial.GARNET));
	public static final RegistryObject<FeyStone> stoneSpecAquamarine = register(FeyStone.ID_SPEC_AQUAMARINE, () -> new FeyStone(FeySlotType.SPECIALIZATION, FeyStoneMaterial.AQUAMARINE));
	//public static final RegistryObject<FeyStone> stoneSpecRuby = register(FeyStone.ID_SPEC_RUBY, () -> new FeyStone());
	//public static final RegistryObject<FeyStone> stoneSpecSapphire = register(FeyStone.ID_SPEC_SAPPHIRE, () -> new FeyStone());
	//public static final RegistryObject<FeyStone> stoneUpgradeEmerald = register(FeyStone.ID_UPGRADE_EMERALD, () -> new FeyStone());
	//public static final RegistryObject<FeyStone> stoneUpgradeGarnet = register(FeyStone.ID_UPGRADE_GARNET, () -> new FeyStone());
	//public static final RegistryObject<FeyStone> stoneUpgradeAquamarine = register(FeyStone.ID_UPGRADE_AQUAMARINE, () -> new FeyStone());
	public static final RegistryObject<FeyStone> stoneUpgradeRuby = register(FeyStone.ID_UPGRADE_RUBY, () -> new FeyStone(FeySlotType.UPGRADE, FeyStoneMaterial.RUBY));
	public static final RegistryObject<FeyStone> stoneUpgradeSapphire = register(FeyStone.ID_UPGRADE_SAPPHIRE, () -> new FeyStone(FeySlotType.UPGRADE, FeyStoneMaterial.SAPPHIRE));
	//public static final RegistryObject<FeyStone> stoneDowngradeEmerald = register(FeyStone.ID_DOWNGRADE_EMERALD, () -> new FeyStone());
	//public static final RegistryObject<FeyStone> stoneDowngradeGarnet = register(FeyStone.ID_DOWNGRADE_GARNET, () -> new FeyStone());
	//public static final RegistryObject<FeyStone> stoneDowngradeAquamarine = register(FeyStone.ID_DOWNGRADE_AQUAMARINE, () -> new FeyStone());
	public static final RegistryObject<FeyStone> stoneDowngradeRuby = register(FeyStone.ID_DOWNGRADE_RUBY, () -> new FeyStone(FeySlotType.DOWNGRADE, FeyStoneMaterial.RUBY));
	public static final RegistryObject<FeyStone> stoneDowngradeSapphire = register(FeyStone.ID_DOWNGRADE_SAPPHIRE, () -> new FeyStone(FeySlotType.DOWNGRADE, FeyStoneMaterial.SAPPHIRE));
	public static final RegistryObject<SoulJar> soulJar = register(SoulJar.ID, () -> new SoulJar());
	public static final RegistryObject<TemplateScroll> templateScroll = register(TemplateScroll.ID, () -> new TemplateScroll());
	public static final RegistryObject<TemplateWand> templateWand = register(TemplateWand.ID, () -> new TemplateWand());
	
	public static CreativeModeTab creativeTab;
 	
	
	public static Item.Properties PropBase() {
		return new Item.Properties()
				//.tab(NostrumFairies.creativeTab)
				;
	}
	
	public static Item.Properties PropUnstackable() {
		return PropBase()
				.stacksTo(1);
	}
	
	private static final <T extends Item> RegistryObject<T> register(String id, Supplier<T> item) {
		return ITEMS.register(id, () -> {
			final var rawItem = item.get();
			if (rawItem instanceof ILoreTagged loreTag) {
				LoreRegistry.instance().register(loreTag);
			}
			return rawItem;
		});
	}

	@SubscribeEvent
	public static final void buildCreativeTab(CreativeModeTabEvent.Register event) {
		event.registerCreativeModeTab(NostrumFairies.Loc(NostrumFairies.MODID), b -> {
			b.title(Component.translatable("item_group." + NostrumFairies.MODID))
				.icon(() -> new ItemStack(FairyItems.soulGem.get()))
				.displayItems((params, output) -> {
					output.accept(attackGael.get());
					output.accept(buildGael.get());
					output.accept(logisticsGael.get());
					output.accept(fairyFlute.get());
					output.accept(fairyHarp.get());
					output.accept(fairyOcarina.get());
					output.accept(feyTears.get());
					output.accept(feyEssence.get());
					output.accept(feyCorruptedEssence.get());
					output.accept(feyGolemToken.get());
					output.accept(feyLogicToken.get());
					output.accept(feyBell.get());
					output.accept(feyFlower.get());
					output.accept(feyTablet.get());
					output.accept(soulGem.get());
					output.accept(soulGael.get());
					output.accept(stoneSpecEmerald.get());
					output.accept(stoneSpecGarnet.get());
					output.accept(stoneSpecAquamarine.get());
					output.accept(stoneUpgradeRuby.get());
					output.accept(stoneUpgradeSapphire.get());
					output.accept(stoneDowngradeRuby.get());
					output.accept(stoneDowngradeSapphire.get());
					output.accept(soulJar.get());
					output.accept(templateScroll.get());
					output.accept(templateWand.get());
					
					output.accept(FairyBlocks.bufferChest.get());
					output.accept(FairyBlocks.buildingBlock.get());
					output.accept(FairyBlocks.dwarfCraftingBlock.get());
					output.accept(FairyBlocks.elfCraftingBlock.get());
					output.accept(FairyBlocks.gnomeCraftingBlock.get());
					output.accept(FairyBlocks.farmingBlock.get());
					output.accept(FairyBlocks.feyBush.get());
					output.accept(FairyBlocks.dwarfHome.get());
					output.accept(FairyBlocks.elfHome.get());
					output.accept(FairyBlocks.fairyHome.get());
					output.accept(FairyBlocks.gnomeHome.get());
					output.accept(FairyBlocks.gatheringBlock.get());
					output.accept(FairyBlocks.inputChest.get());
					output.accept(FairyBlocks.logisticsPylon.get());
					output.accept(FairyBlocks.logisticsSensor.get());
					output.accept(FairyBlocks.magicLightBright.get());
					output.accept(FairyBlocks.magicLightMedium.get());
					output.accept(FairyBlocks.magicLightDim.get());
					output.accept(FairyBlocks.magicLightUnlit.get());
					output.accept(FairyBlocks.miningBlock.get());
					output.accept(FairyBlocks.outputChest.get());
					output.accept(FairyBlocks.outputPanel.get());
					output.accept(FairyBlocks.reinforcedIronChest.get());
					output.accept(FairyBlocks.reinforcedGoldChest.get());
					output.accept(FairyBlocks.reinforcedDiamondChest.get());
					output.accept(FairyBlocks.storageChest.get());
					output.accept(FairyBlocks.storageMonitor.get());
					output.accept(FairyBlocks.woodcuttingBlock.get());
				})
				.build();
		});
		
	}
	
}
