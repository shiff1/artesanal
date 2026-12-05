package com.Krakedev.artesanal.test;

import com.Krakedev.artesanal.Maquina;

public class TestLlenar {

	public static void main(String[] args) {
		Maquina Rubia = new Maquina("Plisener", "cerveza fria", 0.02,8000, "M001");
		Rubia.LlenarMquina();
		Rubia.imprimir();
		
	    Maquina negra = new Maquina ("Club", "Cerveza buena", 0.03, "M001");
	    negra.imprimir();
	    negra.LlenarMquina();
	    negra.imprimir();

	}

}
