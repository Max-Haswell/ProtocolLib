package com.comphenix.protocol.concurrency;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Iterator;
import java.util.Map;

import org.bukkit.entity.Player;
import org.junit.Test;

public class ConcurrentPlayerMapTest {
	@Test
	public void iteratorRemoveTargetsLastReturnedEntryAfterLookahead() {
		ConcurrentPlayerMap<String> map = ConcurrentPlayerMap.usingName();
		Player first = player("first");
		Player second = player("second");
		map.put(first, "one");
		map.put(second, "two");

		Iterator<Map.Entry<Player, String>> iterator = map.entrySet().iterator();
		Player returned = iterator.next().getKey();
		assertTrue(iterator.hasNext());
		iterator.remove();

		assertFalse(map.containsKey(returned));
		assertEquals(1, map.size());
	}

	@Test
	public void entrySetValueUpdatesBackingMap() {
		ConcurrentPlayerMap<String> map = ConcurrentPlayerMap.usingName();
		Player player = player("first");
		map.put(player, "before");

		Map.Entry<Player, String> entry = map.entrySet().iterator().next();
		assertEquals("before", entry.setValue("after"));
		assertEquals("after", map.get(player));
	}

	private Player player(final String name) {
		return (Player) Proxy.newProxyInstance(Player.class.getClassLoader(), new Class<?>[] { Player.class },
				new InvocationHandler() {
					@Override
					public Object invoke(Object proxy, Method method, Object[] args) {
						return "getName".equals(method.getName()) ? name : null;
					}
				});
	}
}
