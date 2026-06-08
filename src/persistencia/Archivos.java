package persistencia;

import modelos.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.LinkedList;

public class Archivos {
	private String rutaMagos;
	private String rutaHechizos;

	public Archivos(String rutaMagos, String rutaHechizos) {
		this.rutaMagos = rutaMagos;
		this.rutaHechizos = rutaHechizos;
	}

	public ArrayList<Hechizo> cargarHechizos() {

		ArrayList<Hechizo> lista = new ArrayList<>();

		try (BufferedReader br = new BufferedReader(new FileReader(rutaHechizos))) {

			String linea;

			while ((linea = br.readLine()) != null) {

				String[] partes = linea.split(";");

				String nombre = partes[0];
				String tipo = partes[1];
				int daño = Integer.parseInt(partes[2]);

				switch (tipo) {

				case "Fuego":
					int duracion = Integer.parseInt(partes[3]);
					lista.add(new HechizoFuego(nombre, daño, duracion));
					break;

				case "Tierra":
					int defensa = Integer.parseInt(partes[3]);
					lista.add(new HechizoTierra(nombre, daño, defensa));
					break;

				case "Planta":
					String[] p = partes[3].split(",");
					lista.add(new HechizoPlanta(nombre, daño, Integer.parseInt(p[0]), Integer.parseInt(p[1])));
					break;

				case "Agua":
					String[] a = partes[3].split(",");
					lista.add(new HechizoAgua(nombre, daño, Integer.parseInt(a[0]), Integer.parseInt(a[1])));
					break;
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return lista;
	}

	public LinkedList<Mago> cargarMagos(ArrayList<Hechizo> catalogo) {

		LinkedList<Mago> lista = new LinkedList<>();

		try (BufferedReader br = new BufferedReader(new FileReader(rutaMagos))) {

			String linea;

			while ((linea = br.readLine()) != null) {

				String[] partes = linea.split(";");

				String nombre = partes[0];
				String[] nombresHechizos = partes[1].split("\\|");

				Mago m = new Mago(nombre);

				for (String nombreHechizo : nombresHechizos) {

					for (Hechizo h : catalogo) {

						if (h.getNombre().equals(nombreHechizo)) {
							m.agregarHechizo(h);
							break;
						}
					}
				}

				lista.add(m);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return lista;
	}

	public void guardarHechizos(ArrayList<Hechizo> hechizos) {
	}

	public void guardarMagos(LinkedList<Mago> magos) {
	}
}