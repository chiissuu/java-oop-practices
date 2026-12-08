package com.utad.poo.tema4.practica1;

public class Process {

    private static int contadorPID = 1;  // Genera PID automáticamente

    protected Integer PID;
    protected String nombre;
    protected Prioridad prioridad;
	
	//Constructores
	//Constructor con 1 parametro, se le asigan prioridad 2 (Media) por defecto
	public Process (String nombre) {
		this.PID = contadorPID++; // Cada vez que se crea un nuevo objeto se le asigna una PID nuevo
        this.nombre = nombre;
        this.prioridad = Prioridad.MEDIA;

	}

	// Constructor con dos parametros
	public Process (String nombre, Prioridad prioridad) {
		this.PID = contadorPID++; // Cada vez que se crea un nuevo objeto se le asigna una PID nuevo
        this.nombre = nombre;
        this.prioridad = prioridad;

	}
	
	
	
    public static int getContadorPID() {
		return contadorPID;
	}

	public static void setContadorPID(int contadorPID) {
		Process.contadorPID = contadorPID;
	}

	public Integer getPID() {
		return PID;
	}

	public void setPID(Integer pID) {
		PID = pID;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Prioridad getPrioridad() {
		return prioridad;
	}

	public void setPrioridad(Prioridad prioridad) {
		this.prioridad = prioridad;
	}

	// toString
    @Override
    public String toString() {
        return "Process [PID=" + PID + ", Nombre=" + nombre + ", Prioridad=" + prioridad.getValor() + "]";
    }
	
}


