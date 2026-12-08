package com.utad.poo.tema4.practica2;

public class Rectangle extends GeometricFigure {
	
    // 1 · Atributos
    private Double base;
    private Double altura;

    // 2 · Constructor
    public Rectangle(String tag, Double base, Double altura) {
        super(tag); // llamamos al constructor de la clase abstracta GeometricFigure
        this.base = base;
        this.altura = altura;
    }

    // 3 · Getters y Setters
    public Double getBase() {
        return base;
    }

    public void setBase(Double base) {
        this.base = base;
    }

    public Double getAltura() {
        return altura;
    }

    public void setAltura(Double altura) {
        this.altura = altura;
    }

    // 4 · Métodos de la interfaz
    @Override
    public String getFigureType() {
        return "Rectángulo";
    }

    @Override
    public Double area() {
        return base * altura;
    }

    @Override
    public void drawTxt() {
        for (int i = 0; i < altura; i++) {
            for (int j = 0; j < base; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
