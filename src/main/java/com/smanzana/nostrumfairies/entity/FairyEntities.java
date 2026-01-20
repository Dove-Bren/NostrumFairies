package com.smanzana.nostrumfairies.entity;

import com.smanzana.nostrumfairies.NostrumFairies;
import com.smanzana.nostrumfairies.entity.fey.EntityDwarf;
import com.smanzana.nostrumfairies.entity.fey.EntityDwarfBuilder;
import com.smanzana.nostrumfairies.entity.fey.EntityDwarfCrafter;
import com.smanzana.nostrumfairies.entity.fey.EntityElf;
import com.smanzana.nostrumfairies.entity.fey.EntityElfArcher;
import com.smanzana.nostrumfairies.entity.fey.EntityElfCrafter;
import com.smanzana.nostrumfairies.entity.fey.EntityFairy;
import com.smanzana.nostrumfairies.entity.fey.EntityGnome;
import com.smanzana.nostrumfairies.entity.fey.EntityGnomeCollector;
import com.smanzana.nostrumfairies.entity.fey.EntityGnomeCrafter;
import com.smanzana.nostrumfairies.entity.fey.EntityPersonalFairy;
import com.smanzana.nostrumfairies.entity.fey.EntityShadowFey;
import com.smanzana.nostrumfairies.entity.fey.EntityTestFairy;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(modid = NostrumFairies.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class FairyEntities {
	
	public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, NostrumFairies.MODID);

	public static final RegistryObject<EntityType<EntityDwarf>> Dwarf = ENTITIES.register(EntityDwarf.ID, () -> EntityType.Builder.<EntityDwarf>of(EntityDwarf::new, MobCategory.CREATURE).sized(0.6F, .95F).fireImmune().setTrackingRange(128).setUpdateInterval(1).setShouldReceiveVelocityUpdates(false).build(""));
	public static final RegistryObject<EntityType<EntityDwarfBuilder>> DwarfBuilder = ENTITIES.register(EntityDwarfBuilder.ID, () -> EntityType.Builder.<EntityDwarfBuilder>of(EntityDwarfBuilder::new, MobCategory.CREATURE).sized(0.6F, .85F).fireImmune().setTrackingRange(128).setUpdateInterval(1).setShouldReceiveVelocityUpdates(false).build(""));
	public static final RegistryObject<EntityType<EntityDwarfCrafter>> DwarfCrafter = ENTITIES.register(EntityDwarfCrafter.ID, () -> EntityType.Builder.<EntityDwarfCrafter>of(EntityDwarfCrafter::new, MobCategory.CREATURE).sized(0.6F, .8F).fireImmune().setTrackingRange(128).setUpdateInterval(1).setShouldReceiveVelocityUpdates(false).build(""));
	public static final RegistryObject<EntityType<EntityElf>> Elf = ENTITIES.register(EntityElf.ID, () -> EntityType.Builder.<EntityElf>of(EntityElf::new, MobCategory.CREATURE).sized(0.6F, .99F).setTrackingRange(128).setUpdateInterval(1).setShouldReceiveVelocityUpdates(false).build(""));
	public static final RegistryObject<EntityType<EntityElfArcher>> ElfArcher = ENTITIES.register(EntityElfArcher.ID, () -> EntityType.Builder.<EntityElfArcher>of(EntityElfArcher::new, MobCategory.CREATURE).sized(0.6F, .9F).setTrackingRange(128).setUpdateInterval(1).setShouldReceiveVelocityUpdates(false).build(""));
	public static final RegistryObject<EntityType<EntityElfCrafter>> ElfCrafter = ENTITIES.register(EntityElfCrafter.ID, () -> EntityType.Builder.<EntityElfCrafter>of(EntityElfCrafter::new, MobCategory.CREATURE).sized(0.6F, .9F).setTrackingRange(128).setUpdateInterval(1).setShouldReceiveVelocityUpdates(false).build(""));
	public static final RegistryObject<EntityType<EntityFairy>> Fairy = ENTITIES.register(EntityFairy.ID, () -> EntityType.Builder.<EntityFairy>of(EntityFairy::new, MobCategory.CREATURE).sized(0.25F, .25F).setTrackingRange(128).setUpdateInterval(1).setShouldReceiveVelocityUpdates(false).build(""));
	public static final RegistryObject<EntityType<EntityGnome>> Gnome = ENTITIES.register(EntityGnome.ID, () -> EntityType.Builder.<EntityGnome>of(EntityGnome::new, MobCategory.CREATURE).sized(0.3F, .6F).setTrackingRange(128).setUpdateInterval(1).setShouldReceiveVelocityUpdates(false).build(""));
	public static final RegistryObject<EntityType<EntityGnomeCollector>> GnomeCollector = ENTITIES.register(EntityGnomeCollector.ID, () -> EntityType.Builder.<EntityGnomeCollector>of(EntityGnomeCollector::new, MobCategory.CREATURE).sized(0.45F, .4F).setTrackingRange(128).setUpdateInterval(1).setShouldReceiveVelocityUpdates(false).build(""));
	public static final RegistryObject<EntityType<EntityGnomeCrafter>> GnomeCrafter = ENTITIES.register(EntityGnomeCrafter.ID, () -> EntityType.Builder.<EntityGnomeCrafter>of(EntityGnomeCrafter::new, MobCategory.CREATURE).sized(0.45F, .5F).setTrackingRange(128).setUpdateInterval(1).setShouldReceiveVelocityUpdates(false).build(""));
	public static final RegistryObject<EntityType<EntityPersonalFairy>> PersonalFairy = ENTITIES.register(EntityPersonalFairy.ID, () -> EntityType.Builder.<EntityPersonalFairy>of(EntityPersonalFairy::new, MobCategory.CREATURE).sized(0.15F, .15F).setTrackingRange(128).setUpdateInterval(1).setShouldReceiveVelocityUpdates(false).build(""));
	public static final RegistryObject<EntityType<EntityShadowFey>> ShadowFey = ENTITIES.register(EntityShadowFey.ID, () -> EntityType.Builder.<EntityShadowFey>of(EntityShadowFey::new, MobCategory.MONSTER).sized(0.6F, .75F).setTrackingRange(128).setUpdateInterval(1).setShouldReceiveVelocityUpdates(false).build(""));
	public static final RegistryObject<EntityType<EntityTestFairy>> TestFairy = ENTITIES.register(EntityTestFairy.ID, () -> EntityType.Builder.<EntityTestFairy>of(EntityTestFairy::new, MobCategory.CREATURE).sized(0.6F, .6F).setTrackingRange(128).setUpdateInterval(1).setShouldReceiveVelocityUpdates(false).build(""));
	public static final RegistryObject<EntityType<EntityArrowEx>> ArrowEx = ENTITIES.register(EntityArrowEx.ID, () -> EntityType.Builder.<EntityArrowEx>of(EntityArrowEx::new, MobCategory.MISC).sized(.5F, .5F).setTrackingRange(128).setUpdateInterval(1).setShouldReceiveVelocityUpdates(false).build(""));
	
	@SubscribeEvent
	public static void registerEntityPlacement(SpawnPlacementRegisterEvent event) {
		event.register(ShadowFey.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
	}
	
	@SubscribeEvent
	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(Dwarf.get(), EntityDwarf.BuildAttributes().build());
		event.put(DwarfBuilder.get(), EntityDwarfBuilder.BuildBuilderAttributes().build());
		event.put(DwarfCrafter.get(), EntityDwarfCrafter.BuildCrafterAttributes().build());
		event.put(Elf.get(), EntityElf.BuildAttributes().build());
		event.put(ElfArcher.get(), EntityElfArcher.BuildArcherAttributes().build());
		event.put(ElfCrafter.get(), EntityElfCrafter.BuildCrafterAttributes().build());
		event.put(Fairy.get(), EntityFairy.BuildAttributes().build());
		event.put(Gnome.get(), EntityGnome.BuildAttributes().build());
		event.put(GnomeCollector.get(), EntityGnomeCollector.BuildCollectorAttributes().build());
		event.put(GnomeCrafter.get(), EntityGnomeCrafter.BuildCrafterAttributes().build());
		event.put(PersonalFairy.get(), EntityPersonalFairy.BuildPersonalAttributes().build());
		event.put(ShadowFey.get(), EntityShadowFey.BuildAttributes().build());
		event.put(TestFairy.get(), EntityTestFairy.BuildAttributes().build());
	}
	
}
