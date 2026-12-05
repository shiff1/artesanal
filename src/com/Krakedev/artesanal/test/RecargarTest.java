package com.Krakedev.artesanal.test;

import com.Krakedev.artesanal.Maquina;

public class RecargarTest {

	public static void main(String[] args) {
		Maquina rubia = new Maquina ("Pilsener ","Cerveza fria",0.02,8000 , "M001");
		
		System.out.println("---------- Estado Inicial-----------");
		
		rubia.imprimir();
		
		System.out.println("-----------Recargar 1--------------");
		
	    boolean resultado = rubia.recargarCerveza(3000);
	    
	    
		System.out.println("¿se recargo correctamente?"+resultado);
		rubia.imprimir();
		
        System.out.println("-----------Recargar 2--------------");
		
	     resultado = rubia.recargarCerveza(2000);
	    
	    
		System.out.println("¿se recargo correctamente?"+resultado);
		rubia.imprimir();
		
		 System.out.println("-----------Recargar 3--------------");
			
	     resultado = rubia.recargarCerveza(1000);
	    
	    
		System.out.println("¿se recargo correctamente?"+resultado);
		rubia.imprimir();
		

	}

}
