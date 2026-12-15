package com.comphenix.protocol.wrappers.collection;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;

import org.junit.Test;

public class CachedCollectionTest {
	@Test
	public void addingAfterEmptyIterationGrowsCache() {
		CachedCollection<String> collection = new CachedCollection<String>(new LinkedHashSet<String>());
		assertFalse(collection.iterator().hasNext());

		assertTrue(collection.add("value"));
		assertEquals("value", collection.iterator().next());
	}

	@Test
	public void iteratorContinuesAfterRemovingReturnedElement() {
		CachedCollection<String> collection = new CachedCollection<String>(
				new LinkedHashSet<String>(Arrays.asList("one", "two", "three")));
		Iterator<String> iterator = collection.iterator();

		assertEquals("one", iterator.next());
		iterator.remove();
		assertEquals("two", iterator.next());
		assertTrue(iterator.hasNext());
		assertEquals("three", iterator.next());
		assertFalse(iterator.hasNext());
	}
}
