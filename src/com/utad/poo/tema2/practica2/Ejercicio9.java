package com.utad.poo.tema2.practica2;

public class Ejercicio9 {

	public static void main (String[] args) {
		
		//************************************
		
        // 1️ · Declaramos las variables para el ejercicio
        String palabra1 = "Hola";
        String palabra2 = "lector";

        // 2️ · Comprobamos si son iguales
        // v1.equals(v2); para comparar dos variables. Esta en booleano, por lo que 
        // devuelve true si son IGUALES y false si NO lo son
        boolean iguales = palabra1.equals(palabra2);
        
        if (iguales == false) {
            System.out.println("1. Las palabras NO son iguales");
        } else {
            System.out.println("1. Las palabras SI son iguales");
        }

        // 3️ · Mostrar las longitudes de las palabras
        // Para poner entre comillas una palabra en la impresion: \"" + v + "\"
        // v.length(); imprime la langitud de un string en entero
        System.out.println();
        System.out.println("2.1. Longitud de \"" + palabra1 + "\": " + palabra1.length());
        System.out.println("2.2. Longitud de \"" + palabra2 + "\": " + palabra2.length());

        // 4️ · Mostrar su segundo carácter 
        // v.charAt(posicion a imprimir) PAra impirmir una poscion especifica de un String
        // Se pone el indice en 1 porque empieza en 0
        System.out.println();
        System.out.println("3.1. Segunda posicion de \"" + palabra1 + "\": " + palabra1.charAt(1));
        System.out.println("3.2. Segunda posicion de \"" + palabra2 + "\": " + palabra2.charAt(1));

        // 5️ · Concatenar ambas cadenas
        // Para concadenar dos cadenas en java es tan facil como crear una nuevo String y sumarlos
        System.out.println();
        String concatenado = palabra1 + palabra2;
        System.out.println("4. Concatenacion: " + concatenado);

        // 6️ · Imprimir el substring del índice 2 al 6
        // substring(inicio, fin) incluye inicio y excluye fin de un String
        System.out.println();
        String sub = concatenado.substring(2, 6);
        System.out.println("5. Substring (2,6): " + sub);

	}
	
}
