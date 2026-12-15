package com.comphenix.protocol.wrappers;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class EnumWrappersTest {
	@Test
	public void exposesStableWrapperEnumValues() {
		assertEquals(EnumWrappers.ClientCommand.PERFORM_RESPAWN,
				EnumWrappers.ClientCommand.valueOf("PERFORM_RESPAWN"));
		assertEquals(EnumWrappers.ChatVisibility.HIDDEN,
				EnumWrappers.ChatVisibility.valueOf("HIDDEN"));
		assertEquals(EnumWrappers.Difficulty.HARD,
				EnumWrappers.Difficulty.valueOf("HARD"));
		assertEquals(EnumWrappers.EntityUseAction.ATTACK,
				EnumWrappers.EntityUseAction.valueOf("ATTACK"));
		assertEquals(EnumWrappers.NativeGameMode.CREATIVE,
				EnumWrappers.NativeGameMode.valueOf("CREATIVE"));
	}
}
