package com.utad.poo.tema2.practica1;

public class Ejemplo5 {
	public static void main(String[] args) {
	
		// 1 · Definicion de variables

			// final | El valor no puede cambiar despues de asigarlo
			final int MAX_ITEMS = 10;
			
			// int [] | Array de enteros con 10 numeros indexados de 0 al 9
			int [] items = { 2, 4, 6, 8, 10, 9, 7, 5, 3, 1};
			boolean found = false;
			int find = 10;
		
		// 2 · Loop while a cambiar al for 
		/*int i = 0;
		while ( (!found) && (i < MAX_ITEMS) ) {
		found = (items[i] == find);
		i++;
		}
		System.out.println(i-1);
		*/
		
		// 2.2 · -- Analisis del codugo personal --
		// Si found se vuelve true, y i es menor a 10 que es la lista entera, 
		// found va a ser el resultado de la compraracion entre la lista de arrays y 10
		// Se aumenta el valor del bucle 
		// Ak funal se imprime el valor donde se quedo el bucle - 1
			// En resumen, se recorre una lista de arrays y si esta coincide con
			// la variable find se sale del bucle y se impirme el indice donde se ha encontrado
		
		// 3 · Bucle for 	
		for (int i = 0; (!found) && (i < MAX_ITEMS); i++) {
			found = (items[i] == find);
			if (found) {
			System.out.println("Encontrado en la posición: " + i);
			// Se pone la impresion del indice dentro ya que en el for la i es variable local a diferencia del while
			}
			
		}
	}
}
