package com.utad.poo.tema3.practica3;

import java.util.ArrayList;
import java.util.List;


public class TestMazo {

	public static void main(String[] args) {
		
        List<Carta> cartas = new ArrayList<>();

        cartas.add(new Carta(3, Palo.OROS));
        cartas.add(new Carta(7, Palo.ESPADAS));
        cartas.add(new Carta(10, Palo.COPAS));
        cartas.add(new Carta(5, Palo.BASTOS));

        // Mostrar todas las cartas
        System.out.println("Cartas en la lista:");
        for (Carta c : cartas) {
            System.out.println(c);
        }

        // Llamar a cartaMasAlta()
        Integer indice = Carta.cartaMasAlta(cartas);
        Carta cartaGanadora = cartas.get(indice);

        // Mostrar resultado
        System.out.println("\nLa carta más alta es:");
        System.out.println(cartaGanadora);

	}
	
	
}
