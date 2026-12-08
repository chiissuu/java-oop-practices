
/* Enunciado
 * Implementar una clase llamada Operacion. Definir dos métodos estáticos que permitan
 * sumar y restar dos valores enteros.
 * */

package com.utad.poo.tema3.practica2;

import java.util.Scanner;

public class Operacion {

	// Se crean los valores por defecto por si no se le pasan parametros al objeto
	public static final Double N1_DEFAULT = 0.0;
	public static final Double N2_DEFAULT = 0.0;

	// Creo los dos formatos de atributos del objeto operaciones
	private Double n1;
	private Double n2;
	
	
	// Contructor principal con los dos parametros qur se introducen
	public Operacion(Double n1, Double n2) {
		this.n1 = n1;
		this.n2 = n2;
	}
	
	// Contructor con un parametros por si solo se le pasa un numero
	public Operacion(Double n1) {
	    this(n1, N2_DEFAULT); 
	    // this sin el punto y dentro de los parentesis (el atributo que se introduce, el default)
	}
	
	// Constructor sin parametros con valores default
	public Operacion() {
		this.n1 = N1_DEFAULT;
		this.n2 = N2_DEFAULT;
	}
	
	
	// Los metodos estaticos no necesitan un objeto para utilizarse
	// Método estático para sumar
    public static double sumar(Double a, Double b) {
        return a + b;
    }

    // Método estático para restar
    public static double restar(Double a, Double b) {
    	
		// Para que no se llege a valores negativos se hace que si un numero en mayor
		// al otro que se cambien de posocion
		if (b > a) {
			return b - a;
		} else {
			return a - b;
		}
    }
	
	// Getters y setters
	public Double getN1() {
		return n1;
	}

	public void setN1(Double n1) {
		this.n1 = n1;
	}

	public Double getN2() {
		return n2;
	}

	public void setN2(Double n2) {
		this.n2 = n2;
	}
	
	// Metodo principal main donde recogeremos los valores y crearemos los objetos y utilizaremos los metodos funcionales con ellos.
	public static void main(String[] args) {
	
		// CReamos el escaner que recogera los avlroes que el usuario escriba por la entrada
		Scanner sc = new Scanner(System.in);
		
		// Le decimos al usuario que escriba los valores que desea para las operaciones
		System.out.print("Escribe el primer numero para las operaciones");
		Double n1 = sc.nextDouble();
		
		System.out.print("Escribe el segundo numero para las operaciones");
		Double n2 = sc.nextDouble();
		
        // Finalmente utlizamos los metodos estaticos de suma y resta que no requieren de la creacion de un objeto
        double resultadoSuma = Operacion.sumar(n1, n2);
        double resultadoResta = Operacion.restar(n1, n2);
        
		System.out.println("El resultado de la suma es: " + resultadoSuma);
		System.out.println("El resultado de la resta es: " + resultadoResta);

		sc.close();

	}
	
}
