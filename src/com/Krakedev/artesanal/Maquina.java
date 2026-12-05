package com.Krakedev.artesanal;

public class Maquina {
	
  private String nombreCerveza;
  private String descripsion;
  private double precioPorMl;
  private double CapacidadMaxima;
  private double CapacidadActual;
  private String Codigo;
  
  public Maquina (String nombreCerveza, String descripsion, double precioPorMl , double CapacidadMaxima, String Codigo) {
	  this.nombreCerveza = nombreCerveza;
	  this.descripsion = descripsion;
	  this.precioPorMl = precioPorMl;
	  this.CapacidadMaxima = CapacidadMaxima;
	  this.CapacidadActual = 0;
	  this.Codigo = Codigo;
  }
  
  public Maquina (String nombreCerveza, String descripsion, double precioPorMl, String Codigo) {
	  this.nombreCerveza = nombreCerveza;
	  this.descripsion = descripsion;
	  this.precioPorMl = precioPorMl;
	  this.CapacidadMaxima = 10000;
	  this.CapacidadActual = 0;
	  this.Codigo = Codigo;
  }
  
  public String getCodigo() {
		return Codigo;
	}
  
  public String getNombreCerveza() {
	return nombreCerveza;
}
  public void setNombreCerveza(String nombreCerveza) {
	this.nombreCerveza = nombreCerveza;
  }
  public String getDescripsion() {
	return descripsion;
  }
  public void setDescripsion(String descripsion) {
	this.descripsion = descripsion;
  }
  public double getPrecioPorMl() {
	return precioPorMl;
  }
  public void setPrecioPorMl(double precioPorMl) {
	this.precioPorMl = precioPorMl;
  }
  public double getCapacidadMaxima() {
	return CapacidadMaxima;
  }
 
  public double getCapacidadActual() {
	return CapacidadActual;
  }
  
  public void imprimir () {
	  String mensaje;
	  
	  mensaje = "Nombrecerveza :"+ nombreCerveza
			  +",Descripcion:"+descripsion +
			  ", Preicio Por Ml:"+ precioPorMl+
			  ", Capacida Maxima:"+ CapacidadMaxima +
			  ",Capacidad Actual:"+ CapacidadActual +
			  ",Codigo:"+ Codigo;
	  System.out.println(mensaje);
			  
			  
  }
  
  public void LlenarMquina() {
	  this.CapacidadActual = this.CapacidadMaxima - 200;
  }
  
  public boolean recargarCerveza(double Cantidad) {
	  double limitePermitido;
	  limitePermitido= CapacidadMaxima-200;
	  if (CapacidadActual +Cantidad<=limitePermitido) {
		  CapacidadActual=CapacidadActual+Cantidad;
		  return true;
		 }else {
			 return false;
		 }
  }
  
  public double servirCerveza(double cantidad){
	  if(CapacidadActual>=cantidad) {
		  CapacidadActual=CapacidadActual-cantidad;
		  double valor;
		  valor= cantidad* precioPorMl;
		  return valor;
		  
		  
	  }else {
		  return 0;
	  }
	  
  }
  
  
  
}
