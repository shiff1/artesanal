package com.Krakedev.artesanal.testJUnit;

import org.junit.jupiter.api.Test;

import com.Krakedev.artesanal.Maquina;

import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestRecargaJunit {
@Test
	public void TestRecargaExitosa() {


		Maquina rubia = new Maquina("Pilsener", "cerveza", 0.02, 800, "M001");
		boolean resultado = rubia.recargarCerveza(300);
		assertTrue(resultado);
		assertEquals(300, rubia.getCapacidadActual(), 0.0001);
	}

	@Test
	public void TestRecargaFallida() {
		Maquina negra = new Maquina("Club", "cerveza fria", 0.03, 800, "M002");
		boolean resultado = negra.recargarCerveza(700);
		assertFalse(resultado);
		assertEquals(0, negra.getCapacidadActual(), 0.0001);

}

}
