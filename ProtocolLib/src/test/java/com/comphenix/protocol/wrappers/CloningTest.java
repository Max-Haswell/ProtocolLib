package com.comphenix.protocol.wrappers;

import static org.junit.Assert.assertEquals;

import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.Assume;
import org.junit.Ignore;

import com.comphenix.protocol.BukkitInitialization;
import com.comphenix.protocol.reflect.cloning.AggregateCloner;

@Ignore("Requires a full CraftBukkit runtime, absent from the HaswellCore compile artifact")
public class CloningTest {
	@BeforeClass
	public static void initializeBukkit() throws IllegalAccessException {
		BukkitInitialization.initializePackage();
	}
	
	@Test
	public void cloneGameProfile() throws Exception {
		try {
			Class.forName("org.bukkit.craftbukkit.v1_7_R4.CraftServer");
		} catch (ClassNotFoundException unavailableServerRuntime) {
			Assume.assumeTrue(false);
		}
		WrappedGameProfile profile = new WrappedGameProfile("8817d9ec-72e6-4abe-a496-cda667c3efe1", "name");
		WrappedGameProfile copy = WrappedGameProfile.fromHandle(
			AggregateCloner.DEFAULT.clone(profile.getHandle())
		);
		
		assertEquals(profile, copy);
	}
}
