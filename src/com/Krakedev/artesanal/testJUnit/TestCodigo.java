package com.Krakedev.artesanal.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.Krakedev.artesanal.Maquina;

public class TestCodigo {

			@Test
			public void codigoConConstructorCompleto() {
				Maquina maquina = new Maquina("IPA", "Cerveza artesanal", 0.02, 1000, "M001");
				assertEquals("M001", maquina.getCodigo());
			}

			// El codigo se guarda desde el constructor de 4 parametros.
			@Test
			public void codigoConConstructorDeCuatroParametros() {
				Maquina maquina = new Maquina("Lager", "Cerveza rubia", 0.04, "M002");
				assertEquals("M002", maquina.getCodigo());
			
		}

}
