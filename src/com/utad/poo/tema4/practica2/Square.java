package com.utad.poo.tema4.practica2;

public class Square extends Rectangle{                                                     
                                                                                          
        // 1 · Constructor   
		// No hace falta definir un atrivuto lado ya que al llamar al supercontructor Rectangle 
		// ya se pasa como tipo Double
	    public Square(String tag, Double lado) {
	        // Llamamos al constructor de Rectangle con base y altura iguales
	        super(tag, lado, lado);
	    } 
         
        // 2 · Metodos
        // Cambiamos el tipo a Cuadrado
        @Override
        public String getFigureType() {
            return "Cuadrado";
        }
}