package com.utad.poo.tema2.practica1;

//a)
public class Ejemplo {
	
	//b)
	public static void main(String[] args) {
		
		//c)
		String shortMsg = "Short Message";
		
		//d)		
		String longMsg = "Loooooooooong message";
		
		//e)
		boolean printShort = true;
		
		//f) (Comento todo para poder compilar) 
		//int counter;
		//System.out.printf("Valor inicial de counter %d\n", counter);
		// El compilador da error debido a que hay que inicializar las variables locales
		// antes de utilizarlas en java. Si fuera un atributo tendria valor de 0. 

		//g, h e i)
		if (printShort) {
			System.out.printf("%s%n", shortMsg);	
			System.out.printf("This is always printed%n");	

		} else {
			System.out.printf("%s%n", longMsg);	
			System.out.printf("This is always printed%n");	
		}
		
		//j)
		for (int i = 1; i <= 10; i++) {
        System.out.printf("Iteración %d: Are we there yet?%n", i);
		}
		
		//k)
		int j = 1; 
        while (j <= 7) {
            System.out.printf("Iteración %d: I'm going to pass this course%n", j);
            j++;		
        }
	}
}




