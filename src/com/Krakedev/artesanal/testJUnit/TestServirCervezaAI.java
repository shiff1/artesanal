package com.Krakedev.artesanal.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.Krakedev.artesanal.Maquina;

public class TestServirCervezaAI {

	private static final double DELTA = 0.0001;

	// Constructor de 5 parametros: se sirve, resta la cantidad y cobra cantidad * precioPorMl.
	@Test
	public void servirConConstructorCompleto() {
		Maquina maquina = new Maquina("IPA", "Cerveza artesanal", 0.02, 1000, "M001");
		maquina.LlenarMquina(); // 800 ml disponibles

		double valorPagar = maquina.servirCerveza(100);

		assertEquals(2.0, valorPagar, DELTA);
		assertEquals(700.0, maquina.getCapacidadActual(), DELTA);
	}

	// Constructor de 4 parametros (capacidad por defecto 10000): cobra bien y resta.
	@Test
	public void servirConConstructorDeCuatroParametros() {
		Maquina maquina = new Maquina("Pilsener", "Cerveza clara", 0.05, "M002");
		maquina.LlenarMquina(); // 9800 ml disponibles

		double valorPagar = maquina.servirCerveza(500);

		assertEquals(25.0, valorPagar, DELTA);
		assertEquals(9300.0, maquina.getCapacidadActual(), DELTA);
	}

	// Servir exactamente toda la cerveza disponible: cobra y deja la maquina en 0.
	@Test
	public void servirTodaLaCervezaDisponible() {
		Maquina maquina = new Maquina("Porter", "Cerveza negra", 0.05, "M003");
		maquina.LlenarMquina(); // 9800 ml
		maquina.servirCerveza(9550); // quedan 250 ml

		double valorPagar = maquina.servirCerveza(250);

		assertEquals(12.5, valorPagar, DELTA);
		assertEquals(0.0, maquina.getCapacidadActual(), DELTA);
	}

	// No hay suficiente cerveza: retorna 0 y la capacidad no cambia.
	@Test
	public void noSirveSiNoHaySuficiente() {
		Maquina maquina = new Maquina("Stout", "Cerveza tostada", 0.03, "M004");
		maquina.LlenarMquina(); // 9800 ml
		maquina.servirCerveza(9700); // quedan 100 ml

		double valorPagar = maquina.servirCerveza(200);

		assertEquals(0.0, valorPagar, DELTA);
		assertEquals(100.0, maquina.getCapacidadActual(), DELTA);
	}

	// Maquina vacia: cualquier pedido retorna 0 y sigue en 0.
	@Test
	public void maquinaVaciaNoSirve() {
		Maquina maquina = new Maquina("Lager", "Cerveza rubia", 0.04, "M005");

		double valorPagar = maquina.servirCerveza(100);

		assertEquals(0.0, valorPagar, DELTA);
		assertEquals(0.0, maquina.getCapacidadActual(), DELTA);
	}
}



