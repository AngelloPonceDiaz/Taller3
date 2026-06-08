package modelos;

import interfaces.Visitor;

public class HechizoAgua extends Hechizo {
	private int cantidadHeal;
	private int presionDeAgua;

	public HechizoAgua(String nombre, int daño, int cantidadHeal, int presionDeAgua) {
		super(nombre, "Agua", daño);
		this.cantidadHeal = cantidadHeal;
		this.presionDeAgua = presionDeAgua;
	}

	public int getCantidadHeal() {
		return cantidadHeal;
	}

	public void setCantidadHeal(int cantidadHeal) {
		this.cantidadHeal = cantidadHeal;
	}

	public int getPresionDeAgua() {
		return presionDeAgua;
	}

	public void setPresionDeAgua(int presionDeAgua) {
		this.presionDeAgua = presionDeAgua;
	}

	@Override
	public double calcularPuntuacion() {
		return (getDaño() + cantidadHeal + presionDeAgua) * 2;
	}

	@Override
	public void accept(Visitor visitor) {
	}

	@Override
	public String toFileString() {
		return null;
	}
}