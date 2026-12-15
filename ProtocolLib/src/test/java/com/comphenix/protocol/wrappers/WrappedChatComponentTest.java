package com.comphenix.protocol.wrappers;

import static org.junit.Assert.assertNotNull;

import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.Assume;

import com.comphenix.protocol.BukkitInitialization;

public class WrappedChatComponentTest {
	@BeforeClass
	public static void initializeBukkit() throws IllegalAccessException {
		BukkitInitialization.initializePackage();
	}
	
	@Test
	public void testText() throws Exception {
		try {
			Class.forName("net.minecraft.server.v1_7_R4.ChatComponentText");
		} catch (ClassNotFoundException unavailableServerRuntime) {
			Assume.assumeTrue("Minecraft server runtime is not on the test classpath", false);
		}
		WrappedChatComponent test = WrappedChatComponent.fromText("Hello.");
		String json = test.getJson();
		
		assertNotNull(json);
	}
}
