package com.krakedev.financiero.entidades.Junit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.entidades.Servicios.Banco;

public class TestTrasferir {

    @Test
    public void testTransferir() {

        Banco banco = new Banco();

        Cliente cliente1 = new Cliente("123", "Diego", "Ortega");
        Cliente cliente2 = new Cliente("456", "Carlos", "Perez");

        Cuenta origen = banco.crearCuenta(cliente1);
        Cuenta destino = banco.crearCuenta(cliente2);

        banco.depositar(500, origen);

        boolean resultado = banco.transferir(100, origen, destino);

        assertTrue(resultado);

        assertEquals(400.0, origen.getSaldoActual(), 0.0001);
        assertEquals(100.0, destino.getSaldoActual(), 0.0001);

    }
}