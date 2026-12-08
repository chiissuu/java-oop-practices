package com.utad.poo.tema4.practica3;

public class CuentaPersonal {

	// 1 · Constantes default
	public static final Double SALDO_DEFAULT = 0.0;
	
	// 2 · Atributos
	protected Integer cuenta;
	protected String nombre;
	protected Double saldo;
	
	// 3 · Constructores
	
	// Contructor con 2 parametros
	public CuentaPersonal (Integer cuenta, String nombre) {
		this(cuenta, nombre, CuentaPersonal.SALDO_DEFAULT);
	}
	
	// Contructor principal con 3 parametros
	public CuentaPersonal (Integer cuenta, String nombre, Double saldo) {
		this.cuenta = cuenta;
		this.nombre = nombre;
		this.saldo = saldo;
	}

	
	// 4 · Getters y Setters
	public Integer getCuenta() {
		return cuenta;
	}

	public void setCuenta(Integer cuenta) {
		this.cuenta = cuenta;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Double getSaldo() {
		return saldo;
	}

	public void setSaldo(Double saldo) {
		this.saldo = saldo;
	}

	// 5 · Metodo toString
	@Override
	public String toString() {
		return "CuentaPersonal [cuenta=" + cuenta + ", nombre=" + nombre + ", saldo=" + saldo + "]";
	}
	
	// 6 · Metodo depositar, que aumenta la cnatidad del saldo con el dinero que se deposita
	public boolean  depositar(double cantidad) {
        this.saldo += cantidad;
        return true;
	}
	
	// 7 · Metodo retirar que se retira la cantidad de saldo dismunuyendo el saldo SI 
	// la cuenta tiene el saldo suficiente para retirar.
	public boolean retirar(double cantidad) {
		if (cantidad > saldo) return false;
        this.saldo -= cantidad;
        return true;
	}
	
	// 8 · Metodo main para probar las anteriores funciones
    public static void main(String[] args) {

        // 8.1 · Crear una cuenta personal con saldo inicial
        CuentaPersonal cuenta1 = new CuentaPersonal(1001, "Jesús León Romero", 500.0);
        System.out.println("Estado inicial de la cuenta:");
        System.out.println(cuenta1);

        // 8.2 · Depositar dinero
        System.out.println("\nIngresando 200€...");
        if (cuenta1.depositar(200)) {
            System.out.println("Ingreso realizado con éxito.");
        } else {
            System.out.println("Error: cantidad no válida.");
        }
        System.out.println("Saldo tras ingreso: " + cuenta1.getSaldo() + "€");

        // 8.3 · Retirar dinero
        System.out.println("\nRetirando 150€...");
        if (cuenta1.retirar(150)) {
            System.out.println("Retirada realizada con éxito.");
        } else {
            System.out.println("Error: saldo insuficiente o cantidad inválida.");
        }
        System.out.println("Saldo tras retirada: " + cuenta1.getSaldo() + "€");

        // 8.4 · Intentar retirar más de lo que hay
        System.out.println("\nIntentando retirar 1000€...");
        if (cuenta1.retirar(1000)) {
            System.out.println("Retirada realizada.");
        } else {
            System.out.println("Error: saldo insuficiente.");
        }

        // 8.5 · Estado final de la cuenta
        System.out.println("\nEstado final de la cuenta:");
        System.out.println(cuenta1);
    }
	
	
}
