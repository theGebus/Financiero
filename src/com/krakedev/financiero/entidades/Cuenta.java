package com.krakedev.financiero.entidades;

public class Cuenta {

	//================Atributos==============
	private String id;
	private double saldoActual;
	private String tipo;
	private Cliente propietario;
	//=============Constructor=============
	
	public Cuenta(String id) {
		propietario = new Cliente("87996", "Diego","Ortega");
		this.id= id;
		this.saldoActual = 0;
		this.tipo = "A";
	}
//=================== Get y Set==============
	

	public String getId() {
		return id;
	}

	public Cliente getCliente() {
		return propietario;
	}


	public void setCliente(Cliente cliente) {
		this.propietario = cliente;
	}


	public void setId(String id) {
		this.id = id;
	}

	public double getSaldoActual() {
		return saldoActual;
	}

	public void setSaldoActual(double saldoActual) {
		this.saldoActual = saldoActual;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
//======================Metodo Imprimir================
	
	public void imprimir() {
		
		System.out.println("Cedula del Cliente  " +propietario.getCedula() );
		System.out.println("id: "+ id);
		System.out.println("Saldo Actual: "+ saldoActual);
		System.out.println("Tipo de Cuenta: "+ tipo);
	}
}
