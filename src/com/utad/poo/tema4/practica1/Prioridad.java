package com.utad.poo.tema4.practica1;

public enum Prioridad {
    NULO(0),
    BAJA(1),
    MEDIA(2),
    ALTA(3),
    MAXIMA(4);

    private int valor;

    Prioridad(int valor) {
        this.valor = valor;
    }

    public int getValor() { 
    	return valor; 
    }
}

