package com.comphenix.protocol;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.util.ArrayDeque;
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

	@Test
	public void leavesUnknownPacketNamesUnconsumed() {
		ArrayDeque<String> args = new ArrayDeque<String>();
		args.add("play");
		args.add("client");
		args.add("1");
		args.add("not-a-packet");

		new PacketTypeParser().parseTypes(args, PacketTypeParser.DEFAULT_MAX_RANGE);

		assertFalse("Unknown trailing input must not be silently accepted", args.isEmpty());
		assertEquals("not-a-packet", args.peek());
	}
}
