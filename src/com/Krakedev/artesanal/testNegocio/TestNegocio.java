package com.Krakedev.artesanal.testNegocio;

import com.Krakedev.artesanal.Maquina;
import com.Krakedev.artesanal.Negocio;

public class TestNegocio {

	public static void main(String[] args) {
		
		    Maquina nueva = new Maquina ("cerveza club", "cerveza fria", 0.02,8000, "M001");
            Negocio negocio1 = new Negocio("Mi negocio",nueva);
             System.out.println("Nombre:"+ negocio1.getNombre());
             System.out.println("Maquina:"+ negocio1.getMaquinaA());
             
             Maquina m1 = negocio1.getMaquinaA();
             double cantidad = m1.getCapacidadActual();
             System.out.println("Capacidad actual: " + cantidad);


	}
	


}
