package com.Krakedev.artesanal.testJUnit;


import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.Test;

import com.Krakedev.artesanal.Cliente;
import com.Krakedev.artesanal.Maquina;
import com.Krakedev.artesanal.Negocio;

public class TestConsumirCliente {
@Test
	public void probarConsumir() {
		
		Maquina MaquinaA = new Maquina("Pilserer", "rubia", 0.002, 8000, "M001");
		Negocio BarDeMoe = new Negocio ("BarDeMoe", MaquinaA);
		Cliente cliente = new Cliente ("Andres", "123456788");
		
		BarDeMoe.cargarMquinaA();
		BarDeMoe.consumirCerveza(cliente, 100);
		
		assertEquals(7700, MaquinaA.getCapacidadActual(), 0.0001);

		assertEquals(0.2, cliente.getTotalCosumido(), 0.0001);
		
		BarDeMoe.consumirCerveza(cliente, 200);
		
		assertEquals(7500, MaquinaA.getCapacidadActual(), 0.0001);

		assertEquals(0.6, cliente.getTotalCosumido(), 0.0001);
		

	
	}

	
	
}
