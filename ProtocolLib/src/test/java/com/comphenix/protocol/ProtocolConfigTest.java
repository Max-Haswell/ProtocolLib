package com.comphenix.protocol;

import static org.junit.Assert.assertEquals;

import java.util.Locale;

import org.junit.Test;

public class ProtocolConfigTest {
	@Test
	public void normalizesInjectionMethodIndependentOfDefaultLocale() {
		Locale previous = Locale.getDefault();
		try {
			Locale.setDefault(new Locale("tr", "TR"));
			assertEquals("NETWORK_HANDLER_FIELDS",
					ProtocolConfig.normalizeInjectionMethod("network handler fields"));
		} finally {
			Locale.setDefault(previous);
		}
	}
}
