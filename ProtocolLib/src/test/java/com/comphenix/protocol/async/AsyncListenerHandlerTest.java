package com.comphenix.protocol.async;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.concurrent.TimeUnit;

import org.junit.Test;

public class AsyncListenerHandlerTest {
	@Test
	public void syncBudgetUsesRequestedUnitAndStopsAtDeadline() {
		long start = 100L;
		long stop = AsyncListenerHandler.calculateStopTime(start, 1, TimeUnit.MILLISECONDS);

		assertEquals(start + 1000000L, stop);
		assertFalse(AsyncListenerHandler.hasTimeLimitElapsed(stop - 1, stop));
		assertTrue(AsyncListenerHandler.hasTimeLimitElapsed(stop, stop));
	}

	@Test
	public void deadlineComparisonHandlesNanoTimeWraparound() {
		long stop = AsyncListenerHandler.calculateStopTime(Long.MAX_VALUE - 5, 10, TimeUnit.NANOSECONDS);

		assertFalse(AsyncListenerHandler.hasTimeLimitElapsed(Long.MAX_VALUE - 1, stop));
		assertTrue(AsyncListenerHandler.hasTimeLimitElapsed(Long.MIN_VALUE + 4, stop));
	}
}
