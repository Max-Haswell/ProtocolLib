package com.comphenix.protocol;

import java.lang.reflect.Method;

import com.google.common.collect.Range;

/** Compatibility helpers for Guava versions bundled by legacy server forks. */
public final class GuavaCompat {
	private GuavaCompat() {
	}

	@SuppressWarnings("unchecked")
	public static <T extends Comparable> Range<T> closedRange(T lower, T upper) {
		try {
			Class<?> factories = Class.forName("com.google.common.collect.Ranges");
			Method closed = factories.getMethod("closed", Comparable.class, Comparable.class);
			return (Range<T>) closed.invoke(null, lower, upper);
		} catch (ClassNotFoundException e) {
			return Range.closed(lower, upper);
		} catch (Exception e) {
			throw new IllegalStateException("Unable to create a closed Guava range", e);
		}
	}
}
