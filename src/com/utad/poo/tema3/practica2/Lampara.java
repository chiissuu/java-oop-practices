
/* Enunciado:
 	* Una clase lámpara (Lampara) que lleve la cuenta de cuántas instancias de dicha
 	* clase se han creado. La variable contadora debe ser privada. En el método main de la
 	* clase programar la instanciación de 5 lámparas según la constante declarada en la clase.
*/


package com.utad.poo.tema3.practica2;



public class Lampara {

    public static final Integer MAX_LAMPARAS = 5; // número máximo de lámparas a crear (Nos lo da el enunciado)
	    // public, para que otras clases conzcan el valor
	    // static, el elemento pertenece a esta clase y no a un objeto
	    // final, el valor no se puede modificar
    
    private static Integer contador = 0; // cuenta cuántas lámparas se han creado (es estática y privada)
    	// private, no se puede cambiar la informacion fuera de esta clase lampara
    
    
     /*	Constructor, metodo que se ejecuta cuando se crea un objeto
	     * Por ello, cada vez que se invoque al contructor se creara un nuevo objeto lampara incrementando al contador
	     * Tambien se imprime por pantalla que se ha creado una lamapara y que su valor ha sido incrementado
     */
    public Lampara() {
        contador++; // cada vez que se crea una nueva lámpara, incrementa el contador
        System.out.println("Lámpara creada. Total de lámparas: " + contador);
    }

    // Getters y setters. click derecho -> source -> Generate getters and setters -> seleccionar ·contador  
    public static Integer getContador() {
		return contador;
	}
    
	public static void setContador(Integer contador) {
		Lampara.contador = contador;
	}

	
	// Metodo principal main public static void main(String[] args) {}
	// Aqui se crean los objetos 
	public static void main(String[] args) {
        
        // Creamos lámparas mediante un bucle for que establezca como limite MAX_LAMPARAS , 5.
        for (int i = 0; i < MAX_LAMPARAS; i++) {
            new Lampara(); // se crean las instancias
        }

        System.out.println("Número final de lámparas creadas: " + Lampara.getContador());
    }
}

