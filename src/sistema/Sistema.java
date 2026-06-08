package sistema;

import modelos.*;
import persistencia.Archivos;
import java.util.ArrayList;
import java.util.LinkedList;

public class Sistema {
	private ArrayList<Hechizo> catalogoHechizos;
	private LinkedList<Mago> magos;
	private Archivos gestor;

	public Sistema(String rutaMagos, String rutaHechizos) {

		gestor = new Archivos(rutaMagos, rutaHechizos);

		catalogoHechizos = gestor.cargarHechizos();
		magos = gestor.cargarMagos(catalogoHechizos);
	}

	public ArrayList<Hechizo> getCatalogoHechizos() {
	    return catalogoHechizos;
	}

	public LinkedList<Mago> getMagos() {
	    return magos;
	}

	public void agregarMago(Mago mago) {
	}

	public void eliminarMago(String nombre) {
	}

	public Mago buscarMago(String nombre) {
		return null;
	}

	public void modificarMago(String nombreActual, String nuevoNombre) {
	}

	public void agregarHechizo(Hechizo hechizo) {
	}

	public void eliminarHechizo(String nombre) {
	}

	public Hechizo buscarHechizo(String nombre) {
		return null;
	}

	public void modificarHechizo(Hechizo h, String nuevoNombre, int nuevoDato) {
	}

	public ArrayList<Hechizo> getTop10Hechizos() {

		ArrayList<Hechizo> top = new ArrayList<>(catalogoHechizos);

		top.sort((h1, h2) -> Double.compare(h2.calcularPuntuacion(), h1.calcularPuntuacion()));

		if (top.size() > 10) {
			return new ArrayList<>(top.subList(0, 10));
		}

		return top;
	}

	public ArrayList<Mago> getTop3Magos() {

		ArrayList<Mago> top = new ArrayList<>(magos);

		top.sort((m1, m2) -> Double.compare(m2.calcularPuntuacion(), m1.calcularPuntuacion()));

		if (top.size() > 3) {
			return new ArrayList<>(top.subList(0, 3));
		}

		return top;
	}
}