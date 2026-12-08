package com.utad.poo.tema2.practica1;

import java.util.Scanner;  // Importamos la clase de java que contiene le scanner

public class Ejercicio6 {
	
	// 6.1 · Función recursiva para el factorial
	public static long factorial(int numerofactorial) {
        if (numerofactorial == 0 || numerofactorial == 1) {
            return 1; // Caso base del factorial
        } else {
            return numerofactorial * factorial(numerofactorial - 1);  // Funcion recursiva que se va a llamar a si misma hasta llegar a 0
        }
    }
	
	public static void main (String[] args) {
		
		// Scanner: clase de java para leer datos de entrada.
		// (Sistem.in): flujo de entrada.
		// 1 · Declaramos la la variable sca de tipo Scanner  que va a leer la entrad del usuario.
		Scanner sc = new Scanner(System.in); // Se crea el scanner
		
        // .nextDouble(); Función para leer un número real double
        // 2 · Leemos el número que nos pide el usuario y lo almacenamos en numerofactorial
		System.out.print("Introduce un numero para hcer su factorial: ");
		int numerofactorial = sc.nextInt(); 
		
			// 2.1 Verificación por si el numero introducido en negativo
			if (numerofactorial < 0) {
			    System.out.println("Error: Introduce un numero postivo");
			    System.exit(1); // Para detenr el programa en java
			}

		
		// 3 · Creamos una variable que alamacene el resultado del factorial para cada bucle
		long resultadofor = 1;
		long resultadowhile = 1;
		long resultadorecursivo;

		
		// 4 · Bucle for para el factorial
		for (int i = 1; i <= numerofactorial; i++) {
			resultadofor = resultadofor * i;
        }

        System.out.println("El factorial de " + numerofactorial + " es: " + resultadofor + "(for)");
        
        // 5 · Bucle while para el factorial   
        int i = 1;
        while (i <= numerofactorial) {
        	resultadowhile = resultadowhile * i;  
            i++;             
        }

        System.out.println("El factorial de " + numerofactorial + " es: " + resultadowhile+ "(while)");
		
		// 6.2 · Llamada de la función recursiva del factorial
        resultadorecursivo = factorial(numerofactorial);
        System.out.println("El factorial de " + numerofactorial + " es: " + resultadorecursivo+ "(recursivo)");

		// 7 · Al final cerramos el scanner para que no ocupe memoria
		sc.close();
	}
}
