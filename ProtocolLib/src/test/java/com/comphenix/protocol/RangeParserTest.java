package com.comphenix.protocol;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import org.junit.Test;

public class RangeParserTest {
	@Test
	public void invalidRangeErrorIncludesLegalBounds() {
		try {
			RangeParser.getRanges("256", PacketTypeParser.DEFAULT_MAX_RANGE);
			fail("Expected out-of-range packet ID to be rejected");
		} catch (IllegalArgumentException e) {
			assertTrue(e.getMessage().contains(PacketTypeParser.DEFAULT_MAX_RANGE.toString()));
		}
	}
}
