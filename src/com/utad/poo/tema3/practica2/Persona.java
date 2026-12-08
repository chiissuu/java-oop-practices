
/* Enunciado:
 * 
 * Declarar una clase Persona con los atributos nombre y edad. Definir un método estático
 * que reciba como parámetros dos objetos de la clase Persona y retorne la que tiene una
 * edad mayor, si son iguales retorne cualquiera de las dos.
 * En el método main, utilizad estas líneas
 * 
 * public static void main(String[] args) {
 * 		Persona persona20 = new Persona("Inés",20);
 * 		Persona persona25 = new Persona("Paco",25);
 * 		System.out.println("Entre Inés y Paco, la mayor es "+
 * 		Persona.mayor(persona20, persona25));
 * }
 *  
 * Resultado esperado:
 * Entre Inés y Paco, la mayor es Persona [nombre=Paco, edad=25]
 * 
 * 
 * */

package com.utad.poo.tema3.practica2;

public class Persona {

	// Se crean los valores por defecto por si no se le pasan parametros al objeto
	public static final String NOMBRE_DEFAULT = "nadie";
	public static final Integer EDAD_DEFAULT = 0;

	// Atributos de la clase Persona
	private String nombre;
	private Integer edad;
	
	// Contructor principal con dos parametros
	public Persona(String nombre, Integer edad) {
		this.nombre = nombre;
		this.edad = edad;
	}
	
	// No hago un constructor con un parametro ya que no tiene sentido hacerlo
	
	// Contructor sin parametros por si no se le pasa nada
	public Persona() {
		this.nombre = NOMBRE_DEFAULT;
		this.edad = EDAD_DEFAULT;
	}
	
	// Getters y Setters
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Integer getEdad() {
		return edad;
	}

	public void setEdad(Integer edad) {
		this.edad = edad;
	}
	
	// Override para que al impirmir el objeto persona no se imprima mal. 
	// Click derecho -> Source -> Generate toString() -> Seleccionar los que tengan ·atributo
	@Override
	public String toString() {
		return "Persona [nombre=" + nombre + ", edad=" + edad + "]";
	}
	
	// Metodo estatico que compara la edad de dos objetos persona 
	public static Persona mayor(Persona p1, Persona p2) {
		
		if(p1.getEdad() > p2.getEdad()) {
			return p1;
		} else {
			return p2;
		}	
	}
	

	// Metodo main suministrado por el ejercicio
	public static void main(String[] args) {
		  Persona persona20 = new Persona("Inés",20);
		  Persona persona25 = new Persona("Paco",25);
		  System.out.println("Entre Inés y Paco, la mayor es " + Persona.mayor(persona20, persona25));
	}
	
}