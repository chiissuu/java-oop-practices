package com.utad.poo.tema4.practica1;

public class RealTimeProgram extends Process{
	
    public RealTimeProgram(String nombre) {
        super(nombre, Prioridad.MAXIMA);
    }

    @Override
	public String toString() {
		return "RealTimeProgram [toString()=" + super.toString() + "]";
	}
    
}