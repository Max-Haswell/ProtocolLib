package com.comphenix.protocol;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import org.junit.Test;

import com.google.common.collect.Range;
import com.google.common.collect.Ranges;

public class RangeParserTest {
	@Test
	public void invalidRangeErrorIncludesLegalBounds() {
		Range<Integer> legalRange = Ranges.closed(1, 5);
		try {
			RangeParser.getRanges("9", legalRange);
			fail("Expected out-of-range packet ID to be rejected");
		} catch (IllegalArgumentException e) {
			assertTrue(e.getMessage().contains(legalRange.toString()));
		}
	}
}
