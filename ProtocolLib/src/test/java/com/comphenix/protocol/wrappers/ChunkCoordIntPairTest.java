package com.comphenix.protocol.wrappers;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class ChunkCoordIntPairTest {
	@Test
	public void storesChunkCoordinates() {
		ChunkCoordIntPair pair = new ChunkCoordIntPair(1, 2);
		assertEquals(1, pair.getChunkX());
		assertEquals(2, pair.getChunkZ());
	}
}
