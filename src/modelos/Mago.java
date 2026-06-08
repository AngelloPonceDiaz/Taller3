package modelos;

import java.util.LinkedList;

public class Mago {
	private String nombre;
	private LinkedList<Hechizo> hechizos;

	public Mago(String nombre) {
		this.nombre = nombre;
		this.hechizos = new LinkedList<>();
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public LinkedList<Hechizo> getHechizos() {
		return hechizos;
	}

	public void setHechizos(LinkedList<Hechizo> hechizos) {
		this.hechizos = hechizos;
	}

	public void agregarHechizo(Hechizo h) {
		hechizos.add(h);
	}

	public void eliminarHechizo(Hechizo h) {
	}

	public double calcularPuntuacion() {

		double total = 0;

		for (Hechizo h : hechizos) {
			total += h.calcularPuntuacion();
		}

		return total;
	}

	public String toFileString() {
		return null;
	}
}