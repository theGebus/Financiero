package com.krakedev.financiero.entidades.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.entidades.Servicios.*;

public class TestCuentaCreada {

    public static void main(String[] args) {

        Banco banco = new Banco();

        Cliente cliente1 = new Cliente("123456", "Diego", "Ortega");
        Cliente cliente2 = new Cliente("789456", "Carlos", "Perez");
        Cliente cliente3 = new Cliente("456123", "Maria", "Lopez");

        // ==============Crear cuentas==================
        Cuenta cuenta1 = banco.crearCuenta(cliente1);
        Cuenta cuenta2 = banco.crearCuenta(cliente2);
        Cuenta cuenta3 = banco.crearCuenta(cliente3);

        // ===============Imprimir cuentas=================
        System.out.println("========= CUENTA 1 =========");
        cuenta1.imprimir();

        System.out.println("\n========= CUENTA 2 =========");
        cuenta2.imprimir();

        System.out.println("\n========= CUENTA 3 =========");
        cuenta3.imprimir();

        //================ Comprobar códigos==================
        System.out.println("\n========= VALIDACIONES =========");

        System.out.println("ID cuenta 1: " + cuenta1.getId());
        System.out.println("ID cuenta 2: " + cuenta2.getId());
        System.out.println("ID cuenta 3: " + cuenta3.getId());

        System.out.println("Ultimo codigo del banco: " + banco.getUltimoCodigo());

    }

}