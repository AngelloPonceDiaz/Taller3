package modelos;

import interfaces.Visitable;
import interfaces.Visitor;

public abstract class Hechizo implements Visitable {
	private String nombre;
	private String tipo;
	private int daño;

	public Hechizo(String nombre, String tipo, int daño) {
		this.nombre = nombre;
		this.tipo = tipo;
		this.daño = daño;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public int getDaño() {
		return daño;
	}

	public void setDaño(int daño) {
		this.daño = daño;
	}

	public abstract double calcularPuntuacion();

	public abstract void accept(Visitor visitor);

	public abstract String toFileString();
}
