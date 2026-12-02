package com.krakedev.financiero.entidades.Junit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.entidades.Servicios.*;

public class  TestPruebaBanco{

    @Test
    public void testCrearCuentasConsecutivas() {

        // Crear banco
        Banco banco = new Banco();

        // Crear clientes
        Cliente cliente1 = new Cliente("123456", "Diego", "Ortega");
        Cliente cliente2 = new Cliente("789456", "Carlos", "Perez");
        Cliente cliente3 = new Cliente("456123", "Maria", "Lopez");

        // Crear cuentas
        Cuenta cuenta1 = banco.crearCuenta(cliente1);
        Cuenta cuenta2 = banco.crearCuenta(cliente2);
        Cuenta cuenta3 = banco.crearCuenta(cliente3);

        // Validar que las cuentas no sean null
        assertNotNull(cuenta1);
        assertNotNull(cuenta2);
        assertNotNull(cuenta3);

        // Validar códigos consecutivos
        assertEquals("1000", cuenta1.getId());
        assertEquals("1001", cuenta2.getId());
        assertEquals("1002", cuenta3.getId());

        // Validar clientes asignados
        assertEquals(cliente1, cuenta1.getCliente());
        assertEquals(cliente2, cuenta2.getCliente());
        assertEquals(cliente3, cuenta3.getCliente());

        // Validar tipo de cuenta
        assertEquals("A", cuenta1.getTipo());
        assertEquals("A", cuenta2.getTipo());
        assertEquals("A", cuenta3.getTipo());

        // Validar saldo inicial
        assertEquals(0.0, cuenta1.getSaldoActual(), 0.0001);
        assertEquals(0.0, cuenta2.getSaldoActual(), 0.0001);
        assertEquals(0.0, cuenta3.getSaldoActual(), 0.0001);

        // Validar último código del banco
        assertEquals(1003, banco.getUltimoCodigo());

    }

}