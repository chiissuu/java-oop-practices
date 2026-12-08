package com.utad.poo.tema2.practica1;

import java.util.Scanner;  // Importamos la clase de java que contiene le scanner

public class Ejercicio7 {
	
	public static void main (String[] args) {
			
		// Scanner: clase de java para leer datos de entrada.
		// (Sistem.in): flujo de entrada.
		// 1 · Declaramos la la variable sca de tipo Scanner  que va a leer la entrad del usuario.
		Scanner sc = new Scanner(System.in); // Se crea el scanner
				
		// .nextDouble(); Función para leer un número real double
		// 2 · Leemos el número que nos pide el usuario y lo almacenamos en tiempo
		System.out.print("Introduce el tiempo del objeto en el recorrido: ");
		double tiempo = sc.nextDouble(); 
				
				// 2.1 Verificación por si el numero introducido en negativo
				if (tiempo < 0) {
				    System.out.println("Error: Introduce el tiempo debe de ser positivo");
				    System.exit(1); // Para detenr el programa en java
				}
		
		// 3 · Incializamos las variables
		// double proque son numeros decimales y no enteros
		double espacioInicial = 5.5;
		double velocidad = 3.2;
		
		// 4 · Calculamos el espacio final con la formula 
		//x = x0 + v ⋅ t
		double espacioFinal = espacioInicial + velocidad * tiempo;
		
		// 5· Finalmnete sacamos el resultado por pantalla
		System.out.println("El espacio recorrido por el objeto es de: " + espacioFinal + "m");
		
		// 6 · Al final cerramos el scanner para que no ocupe memoria
		sc.close();	
	}
}
