package com.utad.poo.tema4.practica1;

public final class NullProcess extends Process {

    private NullProcess() {
        super("null", Prioridad.NULO);
    }

 
    //Proceso nulo (prioridad 0). Debe imprimir exactamente "Proceso nulo"
    @Override
    public String toString() {
        return "Proceso nulo";
    }
}

