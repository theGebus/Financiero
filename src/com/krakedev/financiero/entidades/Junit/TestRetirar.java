package com.krakedev.financiero.entidades.Junit;


import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.entidades.Servicios.*;

public class TestRetirar {

    // Retirar un monto válido
    @Test
    public void testRetirarMontoValido() {

        Banco banco = new Banco();
        Cliente cliente = new Cliente("123", "Diego", "Ortega");

        Cuenta cuenta = banco.crearCuenta(cliente);

        banco.depositar(500, cuenta);

        boolean resultado = banco.retirar(200, cuenta);

        assertTrue(resultado);
        assertEquals(300.0, cuenta.getSaldoActual(), 0.0001);
    }

    // Retirar todo el saldo
    @Test
    public void testRetirarTodoElSaldo() {

        Banco banco = new Banco();
        Cliente cliente = new Cliente("123", "Diego", "Ortega");

        Cuenta cuenta = banco.crearCuenta(cliente);

        banco.depositar(500, cuenta);

        boolean resultado = banco.retirar(500, cuenta);

        assertTrue(resultado);
        assertEquals(0.0, cuenta.getSaldoActual(), 0.0001);
    }

    // Intentar retirar más dinero del disponible
    @Test
    public void testRetirarMasDelSaldo() {

        Banco banco = new Banco();
        Cliente cliente = new Cliente("123", "Diego", "Ortega");

        Cuenta cuenta = banco.crearCuenta(cliente);

        banco.depositar(500, cuenta);

        boolean resultado = banco.retirar(600, cuenta);

        assertFalse(resultado);
        assertEquals(500.0, cuenta.getSaldoActual(), 0.0001);
    }

    // Intentar retirar cero
    @Test
    public void testRetirarCero() {

        Banco banco = new Banco();
        Cliente cliente = new Cliente("123", "Diego", "Ortega");

        Cuenta cuenta = banco.crearCuenta(cliente);

        banco.depositar(500, cuenta);

        boolean resultado = banco.retirar(0, cuenta);

        assertFalse(resultado);
        assertEquals(500.0, cuenta.getSaldoActual(), 0.0001);
    }

    // Intentar retirar un monto negativo
    @Test
    public void testRetirarMontoNegativo() {

        Banco banco = new Banco();
        Cliente cliente = new Cliente("123", "Diego", "Ortega");

        Cuenta cuenta = banco.crearCuenta(cliente);

        banco.depositar(500, cuenta);

        boolean resultado = banco.retirar(-100, cuenta);

        assertFalse(resultado);
        assertEquals(500.0, cuenta.getSaldoActual(), 0.0001);
    }
}
