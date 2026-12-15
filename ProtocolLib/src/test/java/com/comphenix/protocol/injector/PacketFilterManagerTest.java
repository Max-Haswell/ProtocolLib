package com.comphenix.protocol.injector;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

public class PacketFilterManagerTest {
	@Test
	public void observerDistanceSquareDoesNotOverflowIntegerRange() {
		assertEquals(2500000000L, PacketFilterManager.squaredObserverDistance(50000));
	}

	@Test
	public void rejectsNegativeObserverDistance() {
		try {
			PacketFilterManager.squaredObserverDistance(-1);
			fail("Expected a negative observer distance to be rejected");
		} catch (IllegalArgumentException expected) {
			// Expected.
		}
	}
}
