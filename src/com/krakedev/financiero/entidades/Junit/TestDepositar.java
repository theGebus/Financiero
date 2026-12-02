package com.krakedev.financiero.entidades.Junit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.entidades.Servicios.Banco;

public class TestDepositar {

	@Test
	public void testDepositarMontoPositivo() {

	    Banco banco = new Banco();

	    Cliente cliente = new Cliente("123", "Diego", "Ortega");

	    Cuenta cuenta = banco.crearCuenta(cliente);

	    boolean resultado = banco.depositar(100, cuenta);

	    assertTrue(resultado);
	    assertEquals(100.0, cuenta.getSaldoActual(), 0.0001);
	}

	@Test
	public void testDepositarCero() {

	    Banco banco = new Banco();

	    Cliente cliente = new Cliente("123", "Diego", "Ortega");

	    Cuenta cuenta = banco.crearCuenta(cliente);

	    boolean resultado = banco.depositar(0, cuenta);

	    assertFalse(resultado);
	    assertEquals(0.0, cuenta.getSaldoActual(), 0.0001);
	}

	@Test
	public void testDepositarMontoNegativo() {

	    Banco banco = new Banco();

	    Cliente cliente = new Cliente("123", "Diego", "Ortega");

	    Cuenta cuenta = banco.crearCuenta(cliente);

	    boolean resultado = banco.depositar(-50, cuenta);

	    assertFalse(resultado);
	    assertEquals(0.0, cuenta.getSaldoActual(), 0.0001);
	}
}
