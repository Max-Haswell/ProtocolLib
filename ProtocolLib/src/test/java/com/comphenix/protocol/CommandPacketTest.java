package com.comphenix.protocol;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class CommandPacketTest {
	@Test
	public void normalizesSubcommandsIndependentOfDefaultLocale() {
		assertEquals("names", CommandPacket.normalizeSubCommand("NAMES"));
	}

	@Test(expected = IllegalArgumentException.class)
	public void rejectsMissingSubcommand() {
		CommandPacket.normalizeSubCommand(null);
	}

	@Test(expected = IllegalArgumentException.class)
	public void rejectsBlankSubcommand() {
		CommandPacket.normalizeSubCommand("  ");
	}
}
