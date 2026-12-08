package com.utad.poo.tema4.practica3;

public class CuentaCheque extends CuentaPersonal{
	
	// 1 · Atributos
	private Boolean rojos;
	private Double comisionChequeraMensual;
	private Double comisionSaldoInsuficiente;
	
	// 2 · Contructor
	public CuentaCheque(int cuenta, String nombre, double saldo, double comisionChequeraMensual, double comisionSaldoInsuficiente) {
		super(cuenta, nombre, saldo);
		this.comisionChequeraMensual = comisionChequeraMensual;
		this.comisionSaldoInsuficiente = comisionSaldoInsuficiente;
		this.rojos = (saldo < 0);
	}
	
	// 3 · Getters y Setters
	public Boolean getRojos() {
		return rojos;
	}

	public void setRojos(Boolean rojos) {
		this.rojos = rojos;
	}

	public Double getComisionChequeraMensual() {
		return comisionChequeraMensual;
	}

	public void setComisionChequeraMensual(Double comisionChequeraMensual) {
		this.comisionChequeraMensual = comisionChequeraMensual;
	}

	public Double getComisionSaldoInsuficiente() {
		return comisionSaldoInsuficiente;
	}

	public void setComisionSaldoInsuficiente(Double comisionSaldoInsuficiente) {
		this.comisionSaldoInsuficiente = comisionSaldoInsuficiente;
	}

	
	// 4 · Metodo toString
	@Override
	public String toString() {
		return "CuentaCheque [cuenta=" + cuenta + ", nombre=" + nombre + ", saldo=" + saldo
				+ ", comisionChequeraMensual=" + comisionChequeraMensual + ", comisionSaldoInsuficiente="
				+ comisionSaldoInsuficiente + ", rojos=" + rojos + "]";
	}
	
	// 5 · Metodo que aplica comision aplica la comision, 
	// descuenta el importe y actualiza el estado de rojos	
	public void aplicarComisionChequeraMensual() {
        this.saldo -= comisionChequeraMensual;
        this.rojos = (this.saldo < 0);
    }
	
	// 6 · Metodo para retirar dinero pero con comision Si no hay saldo y verificacion de rojos
    public boolean retiraComision(double cantidad) {
    	
    	// Si la cantidad es menor a 0 no se hace nada
        if (cantidad < 0) return false;

        if (this.saldo >= cantidad) {
            // Si hay saldo: retirada normal
            this.saldo -= cantidad;
        } else {
            // Si no hay saldo: se aprueba, se descuenta cantidad + comisión por insuficiencia
            this.saldo -= (cantidad + comisionSaldoInsuficiente);
        }
        
        // se modifica la variable de numeros rojos, si el salfdo es menor a 0
        // boolean TRUE = rojo boolan FALSE = no rojo
        this.rojos = (this.saldo < 0);
        
        return true;
    }
    
    // 7 · Metodo para depositar dinero y quitar numeros rojos
    public boolean depositaComision(double cantidad) {
        if (cantidad < 0) return false;
        
        this.saldo += cantidad;
        
        // Si el saldo es mayor a 0 se quitan los numeros rojos
        if (this.saldo >= 0) {
        	this.rojos = false;
        }
        return true;
    }
    
    // 8 · Metodo principal main de prueba
    public static void main(String[] args) {
        CuentaCheque c = new CuentaCheque(
                3001, "Jesús León Romero", 100.0,
                5.0,   // comisión mensual chequera
                12.0   // comisión por saldo insuficiente
        );

        System.out.println("Inicial: " + c);

        // Retirada con saldo suficiente
        c.retiraComision(60);
        System.out.println("Tras retirar 60: " + c);

        // Retirada SIN saldo suficiente -> se aprueba y aplica comisión insuficiencia
        c.retiraComision(60); // 40 - 60 - 12 = -32 -> en rojos
        System.out.println("Tras retirar 60 sin saldo: " + c);

        // Depósito que saca de rojos
        c.depositaComision(40); // -32 + 40 = 8 -> sale de rojos
        System.out.println("Tras depositar 40: " + c);

        // Aplicar comisión mensual de chequera
        c.aplicarComisionChequeraMensual(); // 8 - 5 = 3
        System.out.println("Tras comisión mensual: " + c);
    }


}
