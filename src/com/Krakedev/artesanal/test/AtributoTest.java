package com.Krakedev.artesanal.test;

import com.Krakedev.artesanal.Maquina;

public class AtributoTest {

	public static void main(String[] args) {
		Maquina rubia = new Maquina("Pilsener","cerveza rubia",0.02,10000, "M002");
		rubia.setNombreCerveza("Golden ale");
		rubia.setDescripsion("cera con aroma mas intenso");
		rubia.imprimir();

	}

}
