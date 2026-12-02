package com.krakedev.financiero.entidades.Servicios;
import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;

public class Banco {

	private int ultimoCodigo = 1000;
	
	public Banco() {}

	public int getUltimoCodigo() {
		return ultimoCodigo;
	}

	public void setUltimoCodigo(int ultimoCodigo) {
		this.ultimoCodigo = ultimoCodigo;
	}
	
	
	public Cuenta crearCuenta(Cliente cliente) {
		
		String codigoStr = ultimoCodigo + "";
		ultimoCodigo ++;
		Cuenta cuenta = new Cuenta(codigoStr);
		cuenta.setCliente(cliente);
		return cuenta;
	}
}
