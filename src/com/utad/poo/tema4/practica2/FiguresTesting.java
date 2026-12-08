package com.utad.poo.tema4.practica2;

public class FiguresTesting {
	
    public static void main(String[] args) {

        // Instanciar un rectangulo
        Rectangle rectangulo = new Rectangle("R1", 6.0, 3.0);

        // Instanciar un cuadrado
        Square cuadrado = new Square("S1", 4.0);

        // Probar los metodos
        System.out.println("---Prueba Rectangulo---");
        rectangulo.printDescription();
        rectangulo.drawTxt();

        System.out.println("\n---Prueba Cuadrado---");
        cuadrado.printDescription();
        cuadrado.drawTxt();

        // Aunque no nos lo pidan probamos el metodo compareTo
        // del principio del enunciado
        System.out.println("\n---compareTo---");
        int resultado = rectangulo.compareTo(cuadrado);
        System.out.println(resultado);



    }

}
