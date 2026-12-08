package com.utad.poo.tema3.practica3;

import java.util.List;

// implements Comparable<Carta>: tengo un relacion de comportamiento que es comparable, puede ordenar
public class Carta implements Comparable<Carta> {
	
	public static final Integer MAX_CARTA_NUM = 7;
	public static final Integer MIN_CARTA_NUM = 1;
	public static final Integer MAX_CARTA_FIG = 12;
	public static final Integer MIN_CARTA_FIG = 10;
	public static final Integer DEFAULT_POSICION = 0;
	
	// Atributos
	private Integer numero;
	private Palo palo;
	private Integer posicionEnMazo;
	
	// 3 · Constructores
	
	// Constructor 2 parametros
	public Carta(Integer numero, Palo palo) {
		this(numero, palo, Carta.DEFAULT_POSICION);
	}
	
	// Contrsuctor pricipal, todos los parametros
	public Carta(Integer numero, Palo palo, Integer posicionEnMazo){
		this.numero = numero;
		this.palo = palo;
		this.posicionEnMazo = posicionEnMazo;
	}
	

	// 4 · Override
	
	// toString, impresion
	@Override
	public String toString() {
		return "Carta [numero=" + numero + ", palo=" + palo + ", posicionEnMazo=" + posicionEnMazo + "]";
	}
	
	// compareTo, comparacion 
	@Override
	public int compareTo(Carta otra) {
		if (this.posicionEnMazo < otra.posicionEnMazo) {
			return -1;
		} else if (this.posicionEnMazo > otra.posicionEnMazo) {
			return 1;
		} else {
			return 0;
		}
	}
	
	//5 · getters y setters

	public Integer getNumero() {
		return numero;
	}

	public void setNumero(Integer numero) {
		this.numero = numero;
	}

	public Palo getPalo() {
		return palo;
	}

	public void setPalo(Palo palo) {
		this.palo = palo;
	}

	public Integer getPosicionEnMazo() {
		return posicionEnMazo;
	}

	public void setPosicionEnMazo(Integer posicionEnMazo) {
		this.posicionEnMazo = posicionEnMazo;
	}
	
	// Pasada una lista de cartas como parámetro devuelve el índice de aquella carta que tiene un número mayor
	public static Integer cartaMasAlta(List <Carta> cartas) {
		
		Carta cartaAlta = cartas.get(0);
		
		Integer indiceCartaAlta = 0;
		
		for(int i=1; i < cartas.size(); i++) {
			
			if (cartaAlta.numero < cartas.get(i).numero) {
				cartaAlta = cartas.get(i);
				indiceCartaAlta = i;
			}
		}
		return indiceCartaAlta;	
	}
}