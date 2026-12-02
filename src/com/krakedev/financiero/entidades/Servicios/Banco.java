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
	
	//==================Crear Cuenta=========================
	public Cuenta crearCuenta(Cliente cliente) {
		
		String codigoStr = ultimoCodigo + "";
		ultimoCodigo ++;
		Cuenta cuenta = new Cuenta(codigoStr);
		cuenta.setCliente(cliente);
		return cuenta;
	}
	//=============Metodo Depositar====================
	public boolean depositar(double monto,Cuenta cuenta) {
		if(monto <= 0) {
			System.out.println("El valor ingresado no es valido:  " + monto);
			return false;
		}else {
			System.out.println("El deposito se relizo exitosamente: " + monto);
			cuenta.setSaldoActual(cuenta.getSaldoActual() + monto);
			return true;
			
		}
	}
	//===============Metodo Retirar===================
	
		public boolean retirar(double monto,Cuenta cuenta) {
			if(monto > 0 && monto <= cuenta.getSaldoActual() ){
				System.out.println("Se realizo correctamente el retiro");
				cuenta.setSaldoActual(cuenta.getSaldoActual() - monto);
				return true;
			}else {
				System.out.println("No se realizo el retiro");
				return false;
			}
		}
		//===================Metodo Transferir===============

		public boolean transferir(double monto, Cuenta origen, Cuenta destino) {

		    if (origen == null || destino == null) {

		        System.out.println("La cuenta origen o destino estan vacias");
		        return false;

		    } else if (retirar(monto, origen)) {

		        depositar(monto, destino);

		        System.out.println("Transferencia realizada correctamente");
		        return true;

		    } else {

		        System.out.println("No se realizo la transferencia");
		        return false;
		    }
		}

		}



