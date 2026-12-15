package com.comphenix.protocol;

import static org.junit.Assert.assertEquals;

import java.util.Locale;

import org.junit.Test;

import com.comphenix.protocol.PacketType.Protocol;
import com.comphenix.protocol.events.ConnectionSide;

public class PacketTypeParserTest {
	@Test
	public void parsesCommandsIndependentOfDefaultLocale() {
		Locale previous = Locale.getDefault();
		try {
			Locale.setDefault(new Locale("tr", "TR"));
			PacketTypeParser parser = new PacketTypeParser();
			assertEquals(ConnectionSide.CLIENT_SIDE, parser.parseSide("CLIENT"));
			assertEquals(Protocol.HANDSHAKING, parser.parseProtocol("HANDSHAKING"));
		} finally {
			Locale.setDefault(previous);
		}
	}
}
