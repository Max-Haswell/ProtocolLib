package com.comphenix.protocol.collections;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import java.util.concurrent.TimeUnit;

import org.junit.Test;

import com.google.common.base.Ticker;

public class ExpireHashMapTest {
	@Test
	public void expirationRemainsCorrectWhenTickerWrapsAround() {
		final long[] now = { Long.MAX_VALUE - 5 };
		Ticker ticker = new Ticker() {
			@Override
			public long read() {
				return now[0];
			}
		};
		ExpireHashMap<String, String> map = new ExpireHashMap<String, String>(ticker);

		map.put("key", "value", 10, TimeUnit.NANOSECONDS);
		assertEquals("value", map.get("key"));

		now[0] += 9;
		assertEquals("value", map.get("key"));

		now[0] += 1;
		assertNull(map.get("key"));
	}
}
