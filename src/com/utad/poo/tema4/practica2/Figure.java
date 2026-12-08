package com.utad.poo.tema4.practica2;

public interface Figure extends Comparable<Figure>  {
	
	@Override
	public int compareTo(Figure otraFigura); // Metodo para comparar un objeto con otro

    public String getTag();             // Devuelve etiqueta o identificador
    
    public String getFigureType();      // Devuelve el tipo de figura (Círculo, Rectángulo, etc.)
    
    public Double area();               // Calcula el área de la figura
    
    public void drawTxt();              // Dibuja la figura en texto (ej. en consola)
    
    public void printDescription();     // Imprime descripción general
	
}
