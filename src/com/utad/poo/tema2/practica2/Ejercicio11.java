package com.utad.poo.tema2.practica2;

public class Ejercicio11 {

	
	// 2 · Función (metodo) para multiplicar dos matrices
    public static int[][] multiplicarMatrices(int[][] A, int[][] B) {
        
    	// 2.1 Dimensiones
        int filasA = A.length;          // nº filas de A
        int columnasA = A[0].length;    // nº columnas de A (para columnas se pone [0])
        int filasB = B.length;          // nº filas de B
        int columnasB = B[0].length;    // nº columnas de B

        // 2.2 Verificar si se pueden multiplicar, si es rectangular: columnasA == filasB
        if (columnasA != filasB) {
            System.out.println("Las matrices no se pueden multiplicar");
            System.exit(1);
        }

        // 2.3 Crear la matriz resultado de tamaño filasA x columnasB (EJ:2x2)
        int[][] resultado = new int[filasA][columnasB];
        System.out.println("La matriz resultado sera (" + filasA + " x " + columnasB + ")"); 

        // 2.4 Bucle para multiplicación
        for (int i = 0; i < filasA; i++) {          // Recorre filas de A
            for (int j = 0; j < columnasB; j++) {   // Recorre columnas de B
                int suma = 0;
                for (int k = 0; k < columnasA; k++) {  // Recorre elementos fila-columna
                    suma += A[i][k] * B[k][j];
                }
                resultado[i][j] = suma;
            }
        }
        return resultado;
    }
    
	// 4· Funcion (metodo) para imprimir la matriz
    public static void imprimirMatriz(int[][] Matriz) {
        for (int i = 0; i < Matriz.length; i++) {
            for (int j = 0; j < Matriz[0].length; j++) {
                System.out.print(Matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }
    
    // Función (metodo) principal main
	public static void main(String[] args) {
        
		// 1 · Definición de variables
		
			// Definir la M1 (f2xc3) (2x3)
	        int[][] matriz1 = {
	            {1, 2, 3},
	            {4, 5, 6}
	        };
	
	        // DEfinir la M2 (f3xc2) (3x2)
	        int[][] matriz2 = {
	            {7, 8},
	            {9, 1},
	            {2, 3}
	        };

        // 3 · Llamamos a la función (metodo )que multiplica las matrices
        int[][] MFinal = multiplicarMatrices(matriz1, matriz2);

        // 5 · Llamamos a la función (metodo )que impirme las matrices las matrices
        System.out.println("Resultado de M1 x M2:");
        imprimirMatriz(MFinal);
    }

}
