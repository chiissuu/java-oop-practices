package com.utad.poo.tema4.practica2;

// Es abstracta ya que no define todos los metodos de la interfaz, solo algunos.
public abstract class GeometricFigure implements Figure {

	// 1· Atributo
    protected String tag; // Identificador de la figura

    // 2 · Constructor
    public GeometricFigure(String tag) {
        this.tag = tag;
    }

    // 3 · Métodos comunes de la interfaz
    	// Ponemos estos metodos como final para que las clases
    	// hijas no modifiquen el contenido
    
    public final String getTag() {
		return tag;
	}

	public final void setTag(String tag) {
		this.tag = tag;
	}

    // Estos métodos se pueden redefinir si se quiere en las subclases
    @Override
    public final int compareTo(Figure otraFigura) {
        return this.area().compareTo(otraFigura.area());
    }
    
    @Override
    public final void printDescription() {
        System.out.println("Tag: " + tag);
        System.out.println("Figure Type: " + getFigureType());
        System.out.println("Area: " + area());
    }

	// 4 · Métodos abstractos que dependen de la figura concreta
    @Override
    public abstract String getFigureType();

    @Override
    public abstract Double area();

    @Override
    public abstract void drawTxt();
    
}
