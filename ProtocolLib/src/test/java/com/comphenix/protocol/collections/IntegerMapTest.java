package com.comphenix.protocol.collections;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class IntegerMapTest {
	@Test
	public void zeroInitialCapacityCanGrowForFirstEntry() {
		IntegerMap<String> map = new IntegerMap<String>(0);

		assertNull(map.put(0, "value"));
		assertEquals("value", map.get(0));
		assertEquals(1, map.size());
	}

	@Test
	public void removingMissingKeysReturnsNull() {
		IntegerMap<String> map = new IntegerMap<String>();

		assertNull(map.remove(100));
	}

	@Test(expected = IllegalArgumentException.class)
	public void removingNegativeKeyIsRejectedConsistently() {
		new IntegerMap<String>().remove(-1);
	}
}
