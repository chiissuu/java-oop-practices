package com.utad.poo.tema3.practica3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PartidaMaximos {

	private List<Jugador> jugadores;
	private Mazo mazo;

	public PartidaMaximos(List<Jugador> jugadores) {
		
        this.mazo = new Mazo();
        this.mazo.barajar();
        this.jugadores = jugadores;

        // Inicializar orden de juego inicial
        for (int i = 0; i < this.jugadores.size(); i++) {
            this.jugadores.get(i).setOrdenEnRonda(i);
        }
        
        // Aseguramos que la lista de jugadores está ordenada por ordenEnRonda
        Collections.sort(this.jugadores);

        this.repartirCartas();
    }

	
    // Reparte las cartas a cada jugador (round-robin hasta vaciar el mazo)
	private void repartirCartas() {
	    int nJugadores = this.jugadores.size();
	    int disponibles = this.mazo.cartasDisponibles();
	    int porJugador = disponibles / nJugadores; // asegura igualdad

	    for (Jugador j : this.jugadores) {
	        List<Carta> lote = this.mazo.darCartas(porJugador); // siguientes n cartas del mazo
	        if (lote != null) {
	            j.getCartas().addAll(lote);  // .addAll para añadir todos los elementos de una coleccion
	        }
	    }
	}

    private void jugarRonda() {
        List<Carta> cartasEchadas = new ArrayList<>();

        // Cada jugador echa su primera carta (alineado al ordenEnRonda actual)
        for (Jugador j : this.jugadores) {
        	
            // Si tu Jugador tiene un método específico (p.ej. jugarCarta()),
            // puedes sustituir la línea de abajo por: Carta c = j.jugarCarta();
            Carta c = j.getCartas().remove(0);
            cartasEchadas.add(c);
            System.out.println(j.getNombre() + " juega " + c);
        }

        // Buscar y establecer ganador de la ronda
        this.establecerGanadorRonda(cartasEchadas);
    }
	
    public void jugarPartida() {
        int contadorRondas = 0;

        // Todos tienen el mismo nº de cartas (reparto equitativo)
        while (this.jugadores.get(0).getCartas().size() > 0) {
            contadorRondas++;
            System.out.println("\nRonda: " + contadorRondas);

            // Se juega una ronda
            this.jugarRonda();

            // Se imprime el marcador tras la ronda
            this.calcularMarcador();

            // Rotar el orden de juego
            this.cambiarOrden();
        }

        // Fin de partida
        System.out.println("\nPartida terminada");
        System.out.println("El ganador de la partida es: " + this.buscarGanador().getNombre());
    }
    
    
	private void calcularMarcador() {
        System.out.println("Resultados:");
        for (Jugador j : this.jugadores) {
            // Asumimos que Jugador expone getPuntuacionTotal()
            System.out.println(" - " + j.getNombre() + ": " + j.getPuntacionEnJuego() + " rondas");
        }
    }
	
	// Busca cual es el jugador que ha obtenido más puntos en la partida
	private Jugador buscarGanador() {

        Jugador ganador = this.jugadores.get(0);
        
        for (int i = 1; i < this.jugadores.size(); i++) {
            if (this.jugadores.get(i).getPuntacionEnJuego() > ganador.getPuntacionEnJuego()) {
                ganador = this.jugadores.get(i);
            }
        }
        return ganador;
    }

	
	// Establece los puntos de la ronda
	private void establecerGanadorRonda(List<Carta> cartasEchadas) {
		  	
		//Se obtiene el índice de la lista de la carta más alta
        Integer indiceCartaGanadora = Carta.cartaMasAlta(cartasEchadas);
                System.out.println("La carta ganadora es " + cartasEchadas.get(indiceCartaGanadora));

        // La posición del jugador coincide con la posición de su carta en cartasEchadas
        for (int i = 0; i < this.jugadores.size(); i++) {
            if (i == indiceCartaGanadora) {
                this.jugadores.get(i).establecerPuntuacion(1);
                System.out.println("Ganador de la ronda: " + this.jugadores.get(i).getNombre());
            } else {
                this.jugadores.get(i).establecerPuntuacion(0);
            }
        }
    }

	// Cambia el orden en el que jugaran en la siguiente ronda
	private void cambiarOrden() {
		for(int i = 0; i < this.jugadores.size(); i++) {
			this.jugadores.get(i).setOrdenEnRonda(i - 1);//cada jugador echará una carta antes en la ronda
			if(i - 1 < 0){//excepto el que iba primero, que pasa a echar su carta de último
				this.jugadores.get(i).setOrdenEnRonda(this.jugadores.size() - 1);
			}
		}
		//ordena los jugadores según el ordenEnRonda
		Collections.sort(this.jugadores);
	}
	
    public static void main(String[] args) {
        // creamos 4 jugadores, los metemos en una lista y simulamos la partida
        Jugador jugador1 = new Jugador("Laura");
        Jugador jugador2 = new Jugador("Sergio");
        Jugador jugador3 = new Jugador("Adrián");
        Jugador jugador4 = new Jugador("Saray");
        List<Jugador> jugadores = new ArrayList<>();

        jugadores.add(jugador1);
        jugadores.add(jugador2);
        jugadores.add(jugador3);
        jugadores.add(jugador4);

        PartidaMaximos partida = new PartidaMaximos(jugadores);
        partida.jugarPartida();
    }
}

	
	
