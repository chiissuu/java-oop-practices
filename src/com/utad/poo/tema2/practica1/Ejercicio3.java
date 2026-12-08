package com.utad.poo.tema2.practica1;

public class Ejercicio3 {
	public static void main (String[] args) {
		for (int column = 0 ; column < 8 ; column++) 
		{
			for (int row = 0 ; row < 8 ; row++)
			{
				if((row + column) % 2 == 0)
					System.out.printf("B");
				else
					System.out.printf("W");
			}
			System.out.println();
		}
	}
}

