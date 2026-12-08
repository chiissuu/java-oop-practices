package com.utad.poo.tema2.practica2;

// Importacion de clases de java
import java.util.Scanner; // Clase para utilizar el scanner
import java.util.concurrent.ThreadLocalRandom; // Clase para poder utilizar el random
import java.util.Locale; // CLase necesario para poner en mayusculas las letras

public class Ahorcado {
			
		// 1 · Atributos o variables de objeto
		
		// Private, solo se puede utilizar en la clase ahorcado
		// Static, pertenece a la clase y no a un objeto
		private static final String[] PALABRAS = {
		        "Paco", "Pilar", "Eva", "Vanessa", "Rafael", "Javier", "Samuel", "Laura"
		    };
		
		private final String palabraOriginal;	  // Palabra elegida random
		private final String palabra;             // versión mayúscula para comparar
	    private final char[] visible;             // estado de la palabra (_ _ A _)
	    private int vidas;
	    private String usadas = "";               // letras introducidas hasta ahora
		
		
	    // 3 · Clase privada que va a elegir una palabra random del String PALABRAS
		private String elegirAleatoria() {
			//ThreadLocalRandom.current(); genera un numero aleatorio
			// .nextInt(PALABRAS.lenght) genera un numero alatorio entre 0 y la longitud del array PALABRAS (8)
	        int idx = ThreadLocalRandom.current().nextInt(PALABRAS.length);
	        return PALABRAS[idx];
	    }
		
		// 2 · Constructor de clase Ahorcado que se ejecuta cuando se incia el juego/prgrama
		public Ahorcado(int vidas) {
	        this.palabraOriginal = elegirAleatoria();
	        this.palabra = palabraOriginal.toUpperCase(Locale.ROOT);
	        this.visible = new char[palabra.length()];
	        for (int i = 0; i < visible.length; i++) {
	            visible[i] = '_';
	        }
	        this.vidas = vidas;
	    }

		// 4 · Función/Metodo principal donde se desarolla todo el codigo
		public void jugar() {
			
			//Inicializamos el scanner
	        Scanner sc = new Scanner(System.in);

	        // Se repite el bucle si hay vidas y no se ha adivinado la palabra
	        while (vidas > 0 && !completada()) {
	            mostrarEstado();
	            System.out.print("Introduce una letra: ");
	            String entrada = sc.nextLine().trim();

	            // ***Verificacion para que solo se introduzca una letra
	            if (entrada.isEmpty() || entrada.length() != 1 ) {
	                System.out.println("Debes introducir una sola letra");
	                continue;
	            }
	            
	            // Convertir la letra introducida a mayuscula por si acaso
	            char letra = Character.toUpperCase(entrada.charAt(0));

	            // Segunda verificacion, si la letra ya fue usada
	            if (usadas.indexOf(letra) != -1) {
	                System.out.println("Ya probaste la letra '" + letra);
	                continue;
	            } else {
	                usadas += letra; // añadimos la letra a la lista de usadas
	            }

	            // Revelar si se acierta o se falla
	            if (!revelarSiAcierte(letra)) {
	                vidas--;
	                System.out.println("Fallo, vidas restantes: " + vidas);
	            } else {
	                System.out.println("Bien, la letra '" + letra + "' está en la palabra.");
	            }
	        }

	        // Resultado final
	        if (completada()) {
	        	System.out.print("\n");
	            System.out.println("HAS GANADO La palabra era: " + palabraOriginal);
	        } else {
	        	System.out.print("\n");
	            System.out.println("GAME OVER. La palabra era: " + palabraOriginal);
	        }

	        sc.close();
	    }

		// Metodo/funcion que se encarga de comprobar si la letra coincide con la palabra random
	    private boolean revelarSiAcierte(char letra) {
	        boolean acierto = false;
	        for (int i = 0; i < palabra.length(); i++) {
	            if (palabra.charAt(i) == letra) {
	                visible[i] = palabraOriginal.charAt(i); // conservar mayúsculas originales
	                acierto = true;
	            }
	        }
	        return acierto;
	    }
	    
	    // Metodo/funcion que comprueba si la palabra ha sido completada comporbado si aun existen _
	    private boolean completada() {
	        for (char c : visible) {
	            if (c == '_') return false;
	        }
	        return true;
	    }
	    
	    // Metodo/Funcion que muestra el estado de la partida cada pasada del bucle
	    private void mostrarEstado() {
	        System.out.println("\nPalabra: " + formatearVisible());
	        System.out.println("Letras usadas: " + usadas);
	        System.out.println("Vidas: " + vidas);
	    }

	    // Metodo/Funcion que crea un nuevo string que indica la cantidad de letras que coinciden en la plabra
	    private String formatearVisible() {
	        StringBuilder sb = new StringBuilder();
	        for (char c : visible) {
	            sb.append(c).append(' ');
	        }
	        return sb.toString().trim();
	    }
	    
	    // 5 · Funcion/Metodo principal main donde se ejecuta la funcion jugar desde el constructor
	    public static void main(String[] args) {
	        new Ahorcado(7).jugar();
	    }
		
	}
