package com.utad.poo.tema2.practica2;

public class Ejercicio10 {

	// 2 · Función clonadora
    public static int[] clonarArray(int[] original) {
    	
        // 2.1 Creamos un nuevo array que tenga el mismo tamaño que el original
    	// variable.lenght devuelve el numero entero de su longitud
        int[] copia = new int[original.length];

        // 2.2 Copiamos elemento a elemento
        for (int i = 0; i < original.length; i++) {
            copia[i] = original[i];
        }

        return copia;
    }

	// Función principal main
	public static void main (String[] args) {
		
		// 1 · Array de enteros 
		int[] numeros = {1, 2, 3, 4, 5};

        // 3 · Llamamos la funcion clonadora
        int[] clon = clonarArray(numeros);

        // 4 · Imprimimos ambos arrays para comprobar
        	// Bucle for-each de Java diferente a C
        	// for (tipo variable : array){codigo que usa la variable}
        	// Lo que hace es recorrer todo el array selecionado con una variable auxiliar
        
        System.out.print("Array ORIGINAL: ");
        for (int n : numeros) {
            System.out.print(n + "  ");
        }
        
        System.out.println();
        System.out.print("Array CLONADO:  ");
        for (int n : clon) {
            System.out.print(n + "  ");
        }

	}

}
