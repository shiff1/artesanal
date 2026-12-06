package com.Krakedev.artesanal.testJUnit;

import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.Test;

import com.Krakedev.artesanal.Cliente;
import com.Krakedev.artesanal.Negocio;

public class TestAsignarCodigoCliente {
    @Test
	public void asignarCodigo (){
		
		Negocio BarDeMoe = new Negocio ();
		Cliente mario = new Cliente ("Mario", "123456789");
		Cliente andres = new Cliente ("Andres", "123456788");
		
		BarDeMoe.asignarCodigoCliente(mario);
		BarDeMoe.asignarCodigoCliente(andres);
		
		assertEquals(100,mario.getCodigo());
		assertEquals(101,andres.getCodigo());
		

	}

}
