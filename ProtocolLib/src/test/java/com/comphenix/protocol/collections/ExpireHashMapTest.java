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

		map.put("short", "short-lived", 3, TimeUnit.NANOSECONDS);
		map.put("long", "long-lived", 10, TimeUnit.NANOSECONDS);

		now[0] += 3;
		assertNull(map.get("short"));
		assertEquals("long-lived", map.get("long"));

		now[0] += 7;
		assertNull(map.get("long"));
	}
}
