package com.utad.poo.tema4.practica1;

public class BackGroundProgram extends Process{
	
    public BackGroundProgram(String nombre) {
        super(nombre, Prioridad.BAJA);
    }

	@Override
	public String toString() {
		return "BackGroundProgram [toString()=" + super.toString() + "]";
	}
    
}
