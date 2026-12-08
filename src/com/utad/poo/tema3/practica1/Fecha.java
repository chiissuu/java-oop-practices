//------------------------
//Programa: T3P1 - Fechas
//Autor: Jesús León Romero Atienza
//Fecha de entrega: 14/10/2025
//------------------------

// Paquete de trabajo
package com.utad.poo.tema3.practica1;

// Clases externas
import java.util.ArrayList; // Para almacenar los objetos fecha en una lista y modificarlos.
import java.util.Calendar; // Para obneter la fecha y hora del sistema
import java.util.Collections; // Trae metodos para trabajar con las listas como .sort()
import java.util.List;	// Define el comportamiento de una lista ordenada

// Comparable<Fecha>, interfaz generica 
public class Fecha implements Comparable<Fecha> {

    // 1 · ### Constantes y atributos ###
    public final static String[] MESES = {
        "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
        "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"
    };

    private Integer day;
    private Integer month;
    private Integer year;

    // 2 · ### Constructores ###
    // 2.1 · Constructor 0 parámetros (toma la fecha actual)
    public Fecha() {
        this(Calendar.getInstance().get(Calendar.DAY_OF_MONTH));
    }

    // 2.2 · Constructor 1 parámetro (String día)
    public Fecha(String day) {
        this(Integer.parseInt(day));
    }

    // 2.3 · Constructor 1 parámetro (Integer día) → toma mes y año actuales
    public Fecha(Integer day) {
        this(day, Calendar.getInstance().get(Calendar.MONTH) + 1);
    }

    // 2.4 · Constructor 2 parámetros (día, mes) → toma año actual
    public Fecha(Integer day, Integer month) {
        this(day, month, Calendar.getInstance().get(Calendar.YEAR));
    }

    // 2.5 · Constructor principal (día, mes, año)
    public Fecha(Integer day, Integer month, Integer year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    // 3 · ### Getters y Setters ###
    public Integer getDay() { return this.day; }
    public void setDay(Integer day) { this.day = day; }

    public Integer getMonth() { return this.month; }
    public void setMonth(Integer month) { this.month = month; }

    public Integer getYear() { return this.year; }
    public void setYear(Integer year) { this.year = year; }

    // 4 · ### Métodos utilitarios ###
    // 4.1 · Convierte número de mes (1..12) a nombre
    private String numMesANombre(int numMes) {
        return MESES[numMes - 1];
    }

    // 4.2 · Días del mes usando los valores del propio objeto
    public Integer diasMes() {
        return diasMes(this.year, this.month);
    }

    // 4.3 · Días del mes usando parámetros year/ month (corrige el uso de this)
    public Integer diasMes(Integer year, Integer month) {
        int dias;
        switch (month) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                dias = 31;
                break;
            case 2:
                // Año bisiesto: divisible por 4 y (no por 100 o sí por 400)
                boolean bisiesto = (year % 4 == 0) && ((year % 100 != 0) || (year % 400 == 0));
                dias = bisiesto ? 29 : 28;
                break;
            default:
                dias = 30;
        }
        return dias;
    }

    // 5 · ### Métodos de comparación y representación ###
    // 5.1 · toString, representacion
    @Override
    public String toString() {
        return this.day + " de " + numMesANombre(this.month) + " de " + this.year;
    }

    // 5.2 · compareTo, comparacion1
    // Devuelve:
    //   1  → this > otraFecha
    //   0  → iguales
    //  -1  → this < otraFecha
    @Override
    public int compareTo(Fecha otraFecha) {
        if (!this.year.equals(otraFecha.year)) {
            return this.year > otraFecha.year ? 1 : -1;
        }
        if (!this.month.equals(otraFecha.month)) {
            return this.month > otraFecha.month ? 1 : -1;
        }
        if (!this.day.equals(otraFecha.day)) {
            return this.day > otraFecha.day ? 1 : -1;
        }
        return 0;
    }

    // 5.3 · equals (mismo año, mes y día), comparacion2
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Fecha)) return false;
        Fecha otra = (Fecha) o;
        return this.compareTo(otra) == 0;
    }

    // 6 · ### Métodos de ayuda de lectura ###
    public boolean esAnterior(Fecha otraFecha) {
        return this.compareTo(otraFecha) < 0;
    }

    public boolean esPosterior(Fecha otraFecha) {
        return this.compareTo(otraFecha) > 0;
    }

    // 7 · ### Metodo Main ###
    public static void main(String[] args) {
        // Objeto con fecha actual (sin parámetros)
        Fecha today = new Fecha();
        System.out.println(today + " cuyo mes tiene " + today.diasMes() + " días");

        // 7-10-(año actual) → se pasa solo el día
        Fecha octubre7 = new Fecha(7);
        System.out.println(octubre7);

        // 10-10-(año actual) → se pasa día y mes
        Fecha octubre10 = new Fecha(10, 10);
        System.out.println(octubre10);

        // 10-10-2003 → se pasa día, mes y año
        Fecha octubre10Del2003 = new Fecha(10, 10, 2003);
        System.out.println(octubre10Del2003);

        // Comparación
        if (octubre7.esAnterior(octubre10)) {
            System.out.println("La fecha " + octubre7 + " es anterior a " + octubre10);
        }

        // Lista y ordenación
        List<Fecha> fechas = new ArrayList<>();
        fechas.add(octubre7);
        fechas.add(octubre10);
        fechas.add(octubre10Del2003);
        System.out.println("Fechas desordenadas " + fechas);

        Collections.sort(fechas);
        System.out.println("Fechas ordenadas " + fechas);
    }
}
