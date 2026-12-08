package com.utad.poo.tema4.practica3;

import com.utad.poo.tema3.practica1.Fecha;

public class CuentaAhorros extends CuentaPersonal{
	
	// 1 · Atributos
	private Fecha fechaVencimiento;
	private Double porcentaje;
	
	
	// 2 · Constructor
	public CuentaAhorros(int cuenta, String nombre, double saldo, Fecha fechaVencimiento, double porcentaje) {
		super(cuenta, nombre, saldo);
		this.fechaVencimiento = fechaVencimiento;
		this.porcentaje = porcentaje;
	}

	
	// 3 · Getters y Setters 
	public Fecha getFechaVencimiento() {
		return fechaVencimiento;
	}


	public void setFechaVencimiento(Fecha fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}


	public Double getPorcentaje() {
		return porcentaje;
	}


	public void setPorcentaje(Double porcentaje) {
		this.porcentaje = porcentaje;
	}
	
	// 4 · Metodo toString
	@Override
	public String toString() {
		return "CuentaAhorros [fechaVencimiento=" + fechaVencimiento + ", porcentaje=" + porcentaje + " %" +  ", getCuenta()="
				+ getCuenta() + ", getNombre()=" + getNombre() + ", getSaldo()=" + getSaldo() + "]";
	}
	
	
	// 5 · Metodo para depositar los intereses el primer dia de cada mes
    public void aplicarInteresMensual() {
        double interes = saldo * (porcentaje / 100.0);
        this.saldo += interes;
        System.out.println("Interés mensual aplicado: +" + interes + "€. Nuevo saldo: " + saldo + "€");
    }

    // 6 · Metodo que solo deja retirar dinero en la fecha de vencimiento
    // Verifica si la fecha de la operacion que se pasa por argumento es la misma que vencimiento, si lo es no deja
    // Si pasa la verificacion se convoca a la funcion de CuentaPersonal y se retira el dinero si la cantidad es menor a la de la cuenta
    public boolean retira(double cantidad, Fecha fechaOperacion) {
        if (!fechaOperacion.equals(fechaVencimiento)) {
            System.out.println("No se puede retirar, solo el día del vencimiento (" + fechaVencimiento + ")");
            return false;	
        }
        return super.retirar(cantidad);
    }

 // 7 · Método main de prueba
 	public static void main(String[] args) {
 		
 		// Crear una fecha de vencimiento
 		Fecha fechaVenc = new Fecha(31, 12, 2025);
 		
 		// Crear una cuenta de ahorros con 1000 € y 2% mensual
 		CuentaAhorros cuenta = new CuentaAhorros(101, "Jesús León", 1000.0, fechaVenc, 2.0);
 		
 		System.out.println("\n--- Estado inicial de la cuenta ---");
 		System.out.println(cuenta);
 		
 		// Aplicamos el interés mensual
 		System.out.println("\nAplicando interés mensual...");
 		cuenta.aplicarInteresMensual();
 		
 		// Intentamos retirar dinero en una fecha incorrecta
 		System.out.println("\nIntentando retirar el 15 de diciembre...");
 		Fecha fechaIncorrecta = new Fecha(15, 12, 2025);
 		cuenta.retira(100, fechaIncorrecta);
 		
 		// Intentamos retirar dinero el día del vencimiento
 		System.out.println("\nIntentando retirar el día del vencimiento...");
 		cuenta.retira(200, fechaVenc);
 		
 		System.out.println("\n--- Estado final de la cuenta ---");
 		System.out.println(cuenta);
 	}

}
