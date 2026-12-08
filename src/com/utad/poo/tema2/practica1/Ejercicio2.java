package com.utad.poo.tema2.practica1;

import java.util.Scanner; // Librería necesaria para poder utilizar el scanner y recoger una entrada del usuario.

public class Ejercicio2 {
	public static void main(String[] args) {
	
		// Scanner: clase de java para leer datos de entrada.
		// (Sistem.in): flujo de entrada.
		// 1 · Declaramos la la variable sca de tipo Scanner  que va a leer la entrad del usuario.
        Scanner sca = new Scanner(System.in);
        
        // .nextDouble(); Función para leer un número real double
        // 2 · Leemos el número que nos pide el usuario y lo almacenamos en número
        System.out.print("Introduce un numero real: ");
        double numero = sca.nextDouble();
		
		// 3 · Alamacenamos en multiplicación el resultado del numero * 20.0 como nos piden.
        double multiplicacion = numero * 20.0;

        // $ · 
        double division1 = multiplicacion / 10.0;
        System.out.println("Multiplicacion/10 = " + division1);
        
        //
        double suma = multiplicacion + numero;

        //
        double division2 = suma / 10.0;
        System.out.println("(Multiplicación + numero)/10 = " + division2);
        
        //
        double resto = suma % 10.0;
        if (resto != 0) {
            System.out.println("Resto de la división = " + resto);
        }
        
        // Cerramos el objeto de Scanner que se ha utilizado
        sca.close();

        
        
	}
}
