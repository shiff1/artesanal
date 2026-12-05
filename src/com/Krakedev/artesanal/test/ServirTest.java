package com.Krakedev.artesanal.test;

import com.Krakedev.artesanal.Maquina;

public class ServirTest {

	public static void main(String[] args) {
	Maquina rubia = new Maquina ("Pilsener ","Cerveza fria",0.02,8000 ,"M001");
		
		System.out.println("---------- Estado Inicial-----------");
		
		rubia.imprimir();
		System.out.println("-------Llenado Maquina---------");
		rubia.LlenarMquina();
		rubia.imprimir();
		
		System.out.println("----------Servir 1000 Ml------------");
		
		double valor;
		valor=rubia.servirCerveza(1000);
		System.out.println("Valor a pagar:"+ valor);
		
        System.out.println("----------Servir 2000 Ml------------");
		
		valor=rubia.servirCerveza(2000);
		System.out.println("Valor a pagar:"+ valor);
		rubia.imprimir();
		
        System.out.println("----------Servir 6000 Ml------------");
		
		valor=rubia.servirCerveza(6000);
		System.out.println("Valor a pagar:"+ valor);
		rubia.imprimir();

	}

}
