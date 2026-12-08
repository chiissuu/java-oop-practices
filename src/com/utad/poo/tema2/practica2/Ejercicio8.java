package com.utad.poo.tema2.practica2;

public class Ejercicio8 {

	public static void main (String[] args) {
		
        // 1· Indicamos donde van a estar las letras y su ASCII
		System.out.println("Letra / ASCII");
		
		// 2 · Hacemos un bucle for que recorra todas las letras minusculas del abecedario
		for (char c = 'a'; c <= 'z'; c++) { 
			 int codigo = (int) c;            // convierte el char a int (ASCII)
			 System.out.println("  "+ c + "      " + codigo);
		}
	}
}
