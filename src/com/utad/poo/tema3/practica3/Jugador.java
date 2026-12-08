package com.utad.poo.tema3.practica3;

import java.util.ArrayList;
import java.util.List;

public class Jugador implements Comparable<Jugador> {
	

	public static final String NOMBRE_DEFAULT = "Sin nombre";
	public static final Integer ORDEN_RONDA_DEFAULT = 0;
	
	private String nombre;
	private List<Carta> cartas;
	private List<Integer> puntuacionEnRonda;
	private Integer puntacionEnJuego;
	private Integer ordenEnRonda;
	
	// Constructores
	
	public Jugador() {
        this(NOMBRE_DEFAULT, new ArrayList<Integer>(), ORDEN_RONDA_DEFAULT);
    }

    public Jugador(String nombre) {
        this(nombre, new ArrayList<Integer>(), ORDEN_RONDA_DEFAULT);
    }
    
    public Jugador(List<Integer> puntuacionEnRonda) {
        this(NOMBRE_DEFAULT, puntuacionEnRonda, ORDEN_RONDA_DEFAULT);
    }

    public Jugador(String nombre, List<Integer> puntuacionEnRonda) {
        this(nombre, puntuacionEnRonda, ORDEN_RONDA_DEFAULT);
    }
	
	// Constructor principal
	public Jugador(String nombre, List<Integer> puntuacionEnRonda, Integer ordenEnRonda) {
		this.nombre = nombre;
        this.cartas = new ArrayList<>();            
		this.puntuacionEnRonda = puntuacionEnRonda;
		this.ordenEnRonda = ordenEnRonda;
		this.puntacionEnJuego = 0;
	}
	
	// Getters y setters
	
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public List<Carta> getCartas() {
		return cartas;
	}

	public void setCartas(List<Carta> cartas) {
		this.cartas = cartas;
	}

	public List<Integer> getPuntuacionEnRonda() {
		return puntuacionEnRonda;
	}

	public void setPuntuacionEnRonda(List<Integer> puntuacionEnRonda) {
		this.puntuacionEnRonda = puntuacionEnRonda;
	}

	public Integer getPuntacionEnJuego() {
		return puntacionEnJuego;
	}

	public void setPuntacionEnJuego(Integer puntacionEnJuego) {
		this.puntacionEnJuego = puntacionEnJuego;
	}

	public Integer getOrdenEnRonda() {
		return ordenEnRonda;
	}

	public void setOrdenEnRonda(Integer ordenEnRonda) {
		this.ordenEnRonda = ordenEnRonda;
	}

	// Override
	
	
	@Override
	public String toString() {
		return "Jugador [nombre=" + nombre + ", cartas=" + cartas + ", puntuacionEnRonda=" + puntuacionEnRonda
				+ ", puntacionEnJuego=" + puntacionEnJuego + ", ordenEnRonda=" + ordenEnRonda + "]";
	}
	
		//Compara el orden de dos jugadores
	@Override
	public int compareTo(Jugador otroJugador) {
		if (otroJugador == null) return 1;
        return Integer.compare(this.ordenEnRonda, otroJugador.ordenEnRonda);
	}

	// Escoge una carta de la lista de cartas del jugador, la devuelve y la elimina de su lista
	public Carta echarCarta() {
		int posCarta = (int) (Math.random() * this.cartas.size());
		Carta cartaEscogida = new Carta(this.cartas.get(posCarta).getNumero(), this.cartas.get(posCarta).getPalo()); 
		cartas.remove(posCarta);
		return cartaEscogida;
	}
	
	// Añade la carta pasada como parámetro a la lista de cartas del jugador
	public void meterCarta(Carta nuevaCarta) {
        if (nuevaCarta != null) {
            if (this.cartas == null) this.cartas = new ArrayList<Carta>();
            this.cartas.add(nuevaCarta);
        }
    }

	
	//Pasada la puntuación de la partida, lo añade a la lista de puntuacioneds de ronda
	public void establecerPuntuacion(Integer puntuacion) {
        if (this.puntuacionEnRonda == null) this.puntuacionEnRonda = new ArrayList<Integer>();
        this.puntuacionEnRonda.add(puntuacion != null ? puntuacion : 0);
        // Actualiza el total para que esté siempre al día
        this.puntacionEnJuego = (this.puntacionEnJuego != null ? this.puntacionEnJuego : 0) + (puntuacion != null ? puntuacion : 0);
    }
	
	//suma todas las puntuaciones de las rondas jugadas y establece cual en la puntuación de la partida para el jugador
	public void calcularPuntuacionPartida() {
        int total = 0;
        if (this.puntuacionEnRonda != null) {
            for (Integer p : this.puntuacionEnRonda) {
                total += (p != null ? p : 0);
            }
        }
        this.puntacionEnJuego = total;
    }
}