/* Enunciado
 * Define una clase Java denominada Circulo que tenga como atributo de clase y constante
 * numeroPi (PI), siendo esta constante de tipo Double y valor 3.1416. Además la clase
 * tendrá el atributo radio (tipo Double) que representa el radio del círculo, y los métodos
 * para obtener y establecer los atributos. También debe disponer de un método para
 * calcular el área del círculo (método area que devuelve el área, el área encerrada por un
 * círculo de radio r es π*r2) y la longitud del círculo (método longitud que devuelve la
 * longitud, la longitud de una circunferencia es igual a 2π*r). En el método main, declara el
 * código que cree un objeto círculo, le pida al usuario el radio y le devuelva el área y la
 * longitud del círculo.
 * */


package com.utad.poo.tema3.practica2;

import java.util.Scanner;

public class Circulo {

	
    // ###### 1. Atributos de clase ######
	
    public static final Double numeroPi = 3.1416;  // Constante PI
	public static final Double RADIO_DEFAULT = 0.0;

    // ###### 2. Atributos de instancia ######
	
    private Double radio;

    // ###### 3. Constructores ######
    
    // Constructor principal que se le pasa el parametro radio
    public Circulo(Double radio) {
        this.radio = radio;
    }

    // Constructor 0 parametros, por defecto
    public Circulo() {
        this.radio = RADIO_DEFAULT;
    }

    

    // ###### 4. Getters y Setters ######
    public Double getRadio() {
        return radio;
    }

    public void setRadio(Double radio) {
        this.radio = radio;
    }

    // ###### 5. Métodos funcionales ######

    // Calcula el área: π * r^2
    public Double area() {
        return numeroPi * Math.pow(radio, 2);
        // el metodo Math.pow() lo que hace es elevar un elemento a lo que queramos
    }

    // Calcula la longitud: 2 * π * r
    public Double longitud() {
        return 2 * numeroPi * radio;
    }

    // ###### 6. Método main ######
    public static void main(String[] args) {
    	
    	// Se crea un scanner para leer la entrada del radio del usuario
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Introduce el radio del círculo: ");
        Double r = sc.nextDouble();
        // Mediante el metodo .nextDouble() se recoge la entreada del usuario en formato double.
        
        // Creamos el objeto circulo y le pasamos como parametro el radio que se acaba de introducir
        Circulo c = new Circulo(r);

        // E imprimimos el area y la longitud del objeto invocando a los metodos funcionales creados anteriormente.
        System.out.println("Área del círculo: " + c.area());
        System.out.println("Longitud del círculo: " + c.longitud());

        sc.close();
    }
}
