package com.smanzana.nostrumfairies.data;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

import com.smanzana.nostrumfairies.NostrumFairies;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.DatapackBuiltinEntriesProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

@Mod.EventBusSubscriber(modid = NostrumFairies.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DataGenerators {

	@SubscribeEvent
	public static void gatherData(GatherDataEvent event) {
		final DataGenerator generator = event.getGenerator();
		final PackOutput output = event.getGenerator().getPackOutput();
		final CompletableFuture<HolderLookup.Provider> provider = event.getLookupProvider();
		final ExistingFileHelper helper = event.getExistingFileHelper();
		
		final RegistrySetBuilder datapackEntryBuilder = new RegistrySetBuilder();
			datapackEntryBuilder.add(ForgeRegistries.Keys.BIOME_MODIFIERS, BiomeModifierGenerator::Bootstrap);
			
		generator.addProvider(event.includeServer(), new DatapackBuiltinEntriesProvider(
				output, provider, datapackEntryBuilder,
				Set.of(NostrumFairies.MODID)
		));
		
		// Providers
		generator.addProvider(event.includeClient(), new AtlasGenerator(output, helper));
	}
}
