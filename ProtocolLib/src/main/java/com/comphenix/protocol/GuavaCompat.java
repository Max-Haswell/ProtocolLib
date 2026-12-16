package com.comphenix.protocol;

import java.lang.reflect.Method;

import com.google.common.collect.Range;

/** Compatibility helpers for Guava versions bundled by legacy server forks. */
public final class GuavaCompat {
	private GuavaCompat() {
	}

	@SuppressWarnings("unchecked")
	public static <T extends Comparable> Range<T> closedRange(T lower, T upper) {
		String rangeName = Range.class.getName();
		String packageName = rangeName.substring(0, rangeName.lastIndexOf('.') + 1);
		ClassLoader loader = Range.class.getClassLoader();
		try {
			Class<?> factories;
			try {
				factories = loader.loadClass(packageName + "Ranges");
			} catch (ClassNotFoundException ignored) {
				factories = Range.class;
			}
			Method closed = factories.getMethod("closed", Comparable.class, Comparable.class);
			return (Range<T>) closed.invoke(null, lower, upper);
		} catch (Exception e) {
			throw new IllegalStateException("Unable to create a closed Guava range using " + rangeName, e);
		}
	}
}
