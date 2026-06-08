package modelos;

import interfaces.Visitor;

public class HechizoTierra extends Hechizo {
	private int mejoraDefensa;

	public HechizoTierra(String nombre, int daño, int mejoraDefensa) {
		super(nombre, "Tierra", daño);
		this.mejoraDefensa = mejoraDefensa;
	}

	public int getMejoraDefensa() {
		return mejoraDefensa;
	}

	public void setMejoraDefensa(int mejoraDefensa) {
		this.mejoraDefensa = mejoraDefensa;
	}

	@Override
	public double calcularPuntuacion() {
		return (getDaño() * mejoraDefensa) / 2.0;
	}

	@Override
	public void accept(Visitor visitor) {
	}

	@Override
	public String toFileString() {
		return null;
	}
}