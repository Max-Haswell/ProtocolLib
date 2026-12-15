package com.comphenix.protocol.wrappers;

import static org.junit.Assert.assertNotNull;

import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.Assume;
import org.junit.Ignore;

import com.comphenix.protocol.BukkitInitialization;

@Ignore("Requires a full CraftBukkit runtime, absent from the HaswellCore compile artifact")
public class WrappedChatComponentTest {
	@BeforeClass
	public static void initializeBukkit() throws IllegalAccessException {
		BukkitInitialization.initializePackage();
	}
	
	@Test
	public void testText() throws Exception {
		try {
			Class.forName("org.bukkit.craftbukkit.v1_7_R4.CraftServer");
		} catch (ClassNotFoundException unavailableServerRuntime) {
			Assume.assumeTrue(false);
		}
		WrappedChatComponent test = WrappedChatComponent.fromText("Hello.");
		String json = test.getJson();
		
		assertNotNull(json);
	}
}
