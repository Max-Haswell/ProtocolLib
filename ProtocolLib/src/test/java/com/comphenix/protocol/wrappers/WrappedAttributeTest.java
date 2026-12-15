package com.comphenix.protocol.wrappers;

import static org.junit.Assert.assertEquals;

import org.junit.Test;
import org.junit.Ignore;

import com.comphenix.protocol.wrappers.WrappedAttributeModifier.Operation;

@Ignore("Requires a running Bukkit server")
public class WrappedAttributeTest {
	@Test
	public void modifierBuilderPreservesWrapperProperties() {
		WrappedAttributeModifier modifier = WrappedAttributeModifier.newBuilder()
				.name("Damage Bonus")
				.amount(5)
				.operation(Operation.ADD_NUMBER)
				.build();

		assertEquals("Damage Bonus", modifier.getName());
		assertEquals(5.0, modifier.getAmount(), 0.0);
		assertEquals(Operation.ADD_NUMBER, modifier.getOperation());
	}
}
