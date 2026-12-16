package com.comphenix.protocol;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import org.junit.Test;

public class RangeParserTest {
	@Test
	public void invalidRangeErrorIncludesLegalBounds() {
		try {
			RangeParser.getRanges("9", GuavaCompat.closedRange(1, 5));
			fail("Expected out-of-range packet ID to be rejected");
		} catch (IllegalArgumentException e) {
			assertTrue(e.getMessage().contains("[1..5]"));
		}
	}
}
