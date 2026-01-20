package com.smanzana.nostrumfairies.effect;

import com.smanzana.nostrumfairies.NostrumFairies;

import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class FeyEffects {
	
	public static final DeferredRegister<MobEffect> EFFECTS = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, NostrumFairies.MODID);

	public static final RegistryObject<FeyVisibilityEffect> feyVisibility = EFFECTS.register(FeyVisibilityEffect.ID, FeyVisibilityEffect::new);
}
