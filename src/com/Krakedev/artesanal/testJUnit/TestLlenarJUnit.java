package com.Krakedev.artesanal.testJUnit;

import org.junit.jupiter.api.Test;

import com.Krakedev.artesanal.Maquina;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class TestLlenarJUnit {

		@Test
		public void testLlenarMaquina() {
			
				Maquina rubia = new Maquina("Pilsener", "cerveza", 0.02, 8000, "M001");
				rubia.LlenarMquina();
				assertEquals(600, rubia.getCapacidadActual(), 0.0001);
		}
	}


