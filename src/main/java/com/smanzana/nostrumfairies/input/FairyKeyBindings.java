package com.smanzana.nostrumfairies.input;

import org.lwjgl.glfw.GLFW;

import net.minecraft.client.KeyMapping;

public class FairyKeyBindings {

	public static final KeyMapping bindingScroll = new KeyMapping("key.wandscroll.desc", GLFW.GLFW_KEY_LEFT_SHIFT, "key.nostrumfairies.desc");
	public static final KeyMapping bindingWandModeForward = new KeyMapping("key.wandmode.forward.desc", GLFW.GLFW_KEY_RIGHT_BRACKET, "key.nostrumfairies.desc");
	public static final KeyMapping bindingWandModeBackward = new KeyMapping("key.wandmode.backward.desc", GLFW.GLFW_KEY_LEFT_BRACKET, "key.nostrumfairies.desc");
	
}
