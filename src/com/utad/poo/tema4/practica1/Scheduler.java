package com.utad.poo.tema4.practica1;

import java.util.ArrayList;
import java.util.List;

public class Scheduler {

    private final int capacidad;
    private final List<Process> cola;

    // Constructor que se le pasa la capacidad maxima de programas en ejecucion
    public Scheduler(int maxPrograms) {
        this.capacidad = maxPrograms;
        this.cola = new ArrayList<>(maxPrograms);
    }

    

    // Metodo que reordena los programas de menor a mayor prioridad.
    // 	SI estos tienen la misma prioridad, el que llego antes se queda antes
    public boolean add(Process proceso) {
    	
    	// SI el proceso esta vacio o es mayor a la capacidad total de programas, 
    	// retorna false y no imprime nada.
        if (proceso == null) return false;
        if (cola.size() >= capacidad) return false;

        int i = 0;
        // Compara por el valor numérico de la prioridad (NO con <= de enums)
        while (i < cola.size() && cola.get(i).getPrioridad().getValor() <= proceso.getPrioridad().getValor()) {
            i++;
        }
        // Insertamos en la posición i (los de mayor prioridad quedarán hacia el final)
        cola.add(i, proceso);
        return true;
    }


    
    // Metodo que devuelve el proximo porgrama quedebe ejecutarse, 
    // SI la lista esta finalmnete vacia, se devuleve el porceso nulo
    public Process next() {
    	
        if (cola.isEmpty()) {
        	return new Process("Proceso nulo", Prioridad.NULO);
        }
        
        return cola.remove(cola.size() - 1);
    }

    // (Opcional) por si quieres ver el estado interno
    @Override
    public String toString() {
        return cola.toString();
    }
    
    public static void main(String[] args) {

    	Process programa1 = new Process("programaNormal", Prioridad.MEDIA);
    	Process programa2 = new RealTimeProgram("tiempoReal");
    	Process programa3 = new BackGroundProgram("segundoPlano");
    	Scheduler planificador = new Scheduler(3);
    	planificador.add(programa1);
    	planificador.add(programa2);
    	planificador.add(programa3);
    	System.out.println(planificador.next());
    	System.out.println(planificador.next());
    	planificador.add(programa3);
    	System.out.println(planificador.next());
    	planificador.add(programa2);
    	System.out.println(planificador.next());
    	System.out.println(planificador.next());
    	//Se devuelve el proceso nulo en caso de no tener procesos
    	System.out.println(planificador.next()); }
    
}
