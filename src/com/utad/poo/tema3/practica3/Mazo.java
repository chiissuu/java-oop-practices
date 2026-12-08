package com.utad.poo.tema3.practica3;

import java.util.ArrayList;
import java.util.Collections; // 
import java.util.List;

public class Mazo {

	public static final Integer MAX_CARTAS = 40;
	private Integer posicionActual;
	private List<Carta> cartas;
	
	// Constructor
	public Mazo() {
		this.posicionActual = 0;
		this.cartas = new ArrayList<Carta>();
		this.crearPalo(Palo.OROS, this.cartas.size()+1);
		this.crearPalo(Palo.COPAS, this.cartas.size()+1);
		this.crearPalo(Palo.ESPADAS, this.cartas.size()+1);
		this.crearPalo(Palo.BASTOS, this.cartas.size()+1);
	}
	
	// Override 
	@Override
	public String toString() {
	return "Mazo [posicionActual=" + posicionActual + ", cartas=" + cartas + "]"; 
	}
	
	// Crea y añade al mazo todas las cartas de un mismo palo
	private void crearPalo(Palo palo, Integer posicionEnMazo) {
		
		// Crea los números del 1 al 7
		for(int i=Carta.MIN_CARTA_NUM; i <= Carta.MAX_CARTA_NUM; i++, posicionEnMazo++) {
			this.cartas.add(new Carta(i, palo, posicionEnMazo));
		}
		
		// Crea las figuaras del 10 al 12
		for(int i=Carta.MIN_CARTA_FIG; i <= Carta.MAX_CARTA_FIG; i++,posicionEnMazo++) {
			this.cartas.add(new Carta(i, palo, posicionEnMazo));
		}
	}
	
	// Barajar las cartas, darles a cada una una posición aleatoria
	public void barajar() {
		
		// Se ponen todas las cartas con posicionEnMazo -1 para poder asignarles después otra posición
		for(int i=0; i < this.cartas.size(); i++) {
			this.cartas.get(i).setPosicionEnMazo(-1); // Utilizamos el -1 para asignar 
			//a las cartas la poscion "sin asignar" temporalmente mientras se baraja 
		}
		
		//para cada una de las cartas de mazo, se busca y asigna una nueva posición al azar
		for(int i=0; i<this.cartas.size(); i++) {
			this.cartas.get(i).setPosicionEnMazo(this.asignaPosicion());
		}
		
		// Se ordenan las cartas en la lista según su posicionEnMazo
		Collections.sort(this.cartas);
	}
	
	// Busca una posición aún no ocupada en la lista de cartas para cada carta
	private Integer asignaPosicion() {

		int posicion;
	
		do {
			posicion = (int) (Math.random () * this.cartas.size() +1);//se saca un número aleatorio entre el 1 y el 40 (nº total de cartas)
			// El (int) () COnvierte el numero aleatorio generado en decimales a int.
			// this.cartes.size() = 40 * Math.random () = 0.0 - 0.99
		} while(posicionOcupada(posicion));//se comprueba si ya está cogida dicha posición y de ser así se busca otra posición
	
		return posicion; //Devuelve la posición en la que estará la carta
	}
	
	// Comprueba si ya existe otra carta con la posicionEnMazo pasada como parámetro (de ser así devuelve true)
	private boolean posicionOcupada(Integer posicion) {
		
		boolean resultado = false;
		
		for (int i =0; i<cartas.size(); i++) {
			if (this.cartas.get(i).getPosicionEnMazo().equals(posicion))
				resultado = true;
			}
		return resultado;
	}
	
	// Comprueba cuantas cartas quedan sin repartir
	public Integer cartasDisponibles(){
		return this.cartas.size() - this.posicionActual;
	}
	
	// Devuelve la siguiente carta en el mazo
	public Carta siguienteCarta() {
		
		Carta siguiente = null;
		
		if(cartasDisponibles() == 0 ) { // Si el número de cartas en el mazo llega a 0, se indica al usuario que ya no quedan más cartas y se devuelve null
			System.out.println("No quedan más cartas en la baraja");
		} else { // Mientras el número de cartas en el mazo no llegue a 0
			siguiente = this.cartas.get(this.posicionActual++);// Se devuelve la carta a la que apunta poscionActual y se suma 1 a dicha variable
		}
		
	return siguiente;
	}
	
	//Devuelve una lista con las tantas cartas como se solicitase
	//o devuleve null si ya no quedan cartas suficientes para devolver
	public List<Carta> darCartas(Integer numCartas){
		
		List<Carta> cartasSolicitadas = null;
		
	// Comprobación si hay suficientes cartas en el mazo
		if (cartasDisponibles() < numCartas) { //Si no hay se indica al usuario
			System.out.println("No hay suficientes cartas en el mazo");
		} else { //Si hay suficientes, se añaden a la lista y se devuelve esa lista
			cartasSolicitadas = new ArrayList<Carta>();
			for(int i = 0 ; i < numCartas; i++) {
				cartasSolicitadas.add(siguienteCarta());
			}
		}
	return cartasSolicitadas;
	}
	
	// Muestra las cartas que ya han salido (las que están desde la primera posición de la lista hasta la anterior a la que apunta posiconActual)
	public void cartasMonton() {
		if (this.posicionActual == 0) {
			System.out.println("Aún no ha salido ninguna carta");
		} else {
			for (int i=0; i<this.posicionActual; i++) {
				System.out.println(this.cartas.get(i));
			}
		}
	}
	
	// Muestra las cartas que aun no han salido (las que están desde la posición que indica poscionActual hasta el final de la baraja
	public void mostrarBaraja() {
		for (int i=this.posicionActual; i<this.cartas.size(); i++) {
			System.out.println(this.cartas.get(i));
		}
	}
	

	
	//Getters y setters
	public Integer getPosicionActual() {
		return posicionActual;
	}
	
	public void setPosicionActual(Integer posicionActual) {
		this.posicionActual = posicionActual;
	}
	
	public List<Carta> getCartas() {
		return cartas;
	}
	
	public void setCartas(List<Carta> cartas) {
		this.cartas = cartas;
	}
	
	public void testBarajarConPosicionCartaForzada(Carta cartaEnPosicion) {
		this.mostrarBaraja();
		System.out.println("Barajamos las cartas antes de barajar de forma forzada");
		this.barajar();
		System.out.println("Se ha forzado a que la carta esté en la posición" + cartaEnPosicion);
		this.mostrarBaraja();
	}

	// Comprueba el correcto funcionamiento de los métodos anteriores
	public void testMazo() {
		
		this.mostrarBaraja();
		
		System.out.println("Barajamos las cartas");
		this.barajar();
		this.mostrarBaraja();
		
		System.out.println("Cartas disponibles: " + this.cartasDisponibles());
		System.out.println("Damos 5 cartas a un jugador");
		List<Carta> reparto1 = this.darCartas(5);
		for(int i=0; i < reparto1.size(); i++) {
			System.out.println(reparto1.get(i));
		}
		
		System.out.println("Cartas disponibles: " + this.cartasDisponibles());
		System.out.println("Mostramos las cartas no repartidas");
		this.mostrarBaraja();
		
		System.out.println("Sacamos una carta para un jugador" + this.darCartas(1));
		System.out.println("Mostramos las 6 cartas que ya han salido");
		this.cartasMonton();
		
		this.darCartas(this.cartasDisponibles());
		this.mostrarBaraja();
	}
	
	public static void main(String[] args) {
		Mazo mazo = new Mazo();
		mazo.testMazo();
		
		mazo.testBarajarConPosicionCartaForzada(new Carta(12,Palo.OROS,1));
		mazo.testBarajarConPosicionCartaForzada(new Carta(3,Palo.ESPADAS,5));
	}
	
}

	
	