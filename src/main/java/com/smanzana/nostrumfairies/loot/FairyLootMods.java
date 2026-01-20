package com.smanzana.nostrumfairies.loot;

import com.mojang.serialization.Codec;
import com.smanzana.nostrumfairies.NostrumFairies;

import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class FairyLootMods {
	
	public static final DeferredRegister<Codec<? extends IGlobalLootModifier>> LOOT_MODS = DeferredRegister.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, NostrumFairies.MODID);

	public static final RegistryObject<Codec<TokenDropMod>> addItem = LOOT_MODS.register(TokenDropMod.ID, () -> TokenDropMod.CODEC);
	
}
