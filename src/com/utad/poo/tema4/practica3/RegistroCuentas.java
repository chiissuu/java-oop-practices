package com.utad.poo.tema4.practica3;

import com.utad.poo.tema3.practica1.Fecha;

import java.util.ArrayList;
import java.util.List;

public class RegistroCuentas{

	// 1 · Atributo
    private final List<CuentaPersonal> cuentas;

    // 2 · Constructor
    public RegistroCuentas() {
        this.cuentas = new ArrayList<>();
    }

    // 3 · Metodo para añadir una cuenta nueva al array de cuentas
    public boolean addCuenta(CuentaPersonal cuenta) {
    	
        if (cuenta == null) {
        	return false;
        }
        
        return cuentas.add(cuenta);
    }

	
    // 4 · Metodo para retirar cuentas de la lista
    public boolean removeCuenta(CuentaPersonal cuenta) {
    	
        if (cuenta == null) {
        	return false;
        }
        
        return cuentas.remove(cuenta);
    }

    // 5 · Metodo (getter) que busca una cuenta en una lista comparando el valor pasado con todas
    // las cuentas en la lista
    public CuentaPersonal getCuentaPersonal(int cuenta) {
        for (CuentaPersonal c : cuentas) {
            if (c.getCuenta().equals(cuenta)) {
                return c;
            }
        }
        return null;
    }
    
    // 6 · Metodo toString
    @Override
    public String toString() {
        return cuentas.toString();
    }
    
	// 7 · Metodo principal main
    public static void main(String[] args) {

        // Crear las cuentas de distintos tipos
        CuentaPersonal cuentaDePaco = new CuentaPersonal(1, "Paco", 10.0);
        CuentaPersonal cuentaDeJose = new CuentaAhorros(2, "Jose", 20.0, new Fecha(31, 12, 2022), 2.0);
        CuentaPersonal cuentaDePilar = new CuentaCheque(3, "Pilar", 30.0, 3.0, 12.0); // comisión mensual, comisión saldo insuficiente

        // Crear registro de cuentas
        RegistroCuentas registroDeCuentas = new RegistroCuentas();

        // Añadir las cuentas (correctamente con el objeto, no la clase)
        registroDeCuentas.addCuenta(cuentaDePaco);
        registroDeCuentas.addCuenta(cuentaDeJose);
        registroDeCuentas.addCuenta(cuentaDePilar);

        // Creamos la variable cuentaDEBusqueda del tipo CuentaPersonal para utiliar sus funciones
        CuentaPersonal cuentaDeBusqueda = null;

        // Buscar la cuenta de José (número 2)
        cuentaDeBusqueda = registroDeCuentas.getCuentaPersonal(2);
        System.out.println("Cuenta de " + cuentaDeBusqueda.getNombre() + " antes de operar:\n" + cuentaDeBusqueda);
        cuentaDeBusqueda.depositar(20);  // +20
        cuentaDeBusqueda.retirar(30);    // -30
        System.out.println("Cuenta de " + cuentaDeBusqueda.getNombre() + " después de operar:\n" + cuentaDeBusqueda);

        System.out.println("\n--------------------------------------\n");

        // Buscar la cuenta de Pilar (número 3)
        cuentaDeBusqueda = registroDeCuentas.getCuentaPersonal(3);
        System.out.println("Cuenta de " + cuentaDeBusqueda.getNombre() + " antes de operar:\n" + cuentaDeBusqueda);
        cuentaDeBusqueda.depositar(20);  // +20
        cuentaDeBusqueda.retirar(60);    // -60 → se aprueba pero pasa a rojos y aplica comisión
        System.out.println("Cuenta de " + cuentaDeBusqueda.getNombre() + " después de operar:\n" + cuentaDeBusqueda);
    }
}
