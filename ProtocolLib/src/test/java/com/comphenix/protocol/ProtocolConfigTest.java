package com.comphenix.protocol;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.File;
import java.util.Locale;

import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;

import org.junit.Test;

public class ProtocolConfigTest {
	@Test
	public void constructorUsesProvidedConfiguration() {
		Plugin plugin = mock(Plugin.class);
		when(plugin.getDataFolder()).thenReturn(new File("target/protocol-config-test"));
		YamlConfiguration supplied = new YamlConfiguration();
		supplied.set("global.debug", true);

		ProtocolConfig config = new ProtocolConfig(plugin, supplied);

		assertTrue(config.isDebug());
	}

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
