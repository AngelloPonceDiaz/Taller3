package menu;

import sistema.Sistema;
import modelos.Hechizo;
import modelos.Mago;
import java.util.*;

public class MenuAnalista {
	private Sistema sistema;
	private Scanner sc;

	public MenuAnalista(Sistema sistema, Scanner sc) {
		this.sistema = sistema;
		this.sc = sc;
	}

	public void mostrarMenu() {

		int opcion;

		do {

			System.out.println("\n===== MENU ANALISTA =====");
			System.out.println("1. Top 10 Mejores Hechizos");
			System.out.println("2. Top 3 Mejores Magos");
			System.out.println("3. Mostrar todos los Hechizos");
			System.out.println("4. Mostrar todos los Magos");
			System.out.println("5. Mostrar todos los Hechizos junto a su puntuacion");
			System.out.println("6. Mostrar todos los Magos junto a su puntuacion");
			System.out.println("0. Volver");

			opcion = sc.nextInt();

			switch (opcion) {

			case 1:
				top10Hechizos();
				break;

			case 2:
				top3Magos();
				break;

			case 3:
				mostrarTodosHechizos();
				break;

			case 4:
				mostrarTodosMagos();
				break;

			case 5:
				mostrarHechizosConPuntaje();
				break;

			case 6:
				mostrarMagosConPuntaje();
				break;

			case 0:
				break;

			default:
				System.out.println("Opcion invalida");
			}

		} while (opcion != 0);
	}

	private void top10Hechizos() {

		System.out.println("Top 10 Hechizos");

		ArrayList<Hechizo> top = sistema.getTop10Hechizos();

		int puesto = 1;

		for (Hechizo h : top) {

			System.out.println(puesto + ". " + h.getNombre() + " - " + h.calcularPuntuacion());

			puesto++;
		}
	}

	private void top3Magos() {

		System.out.println("Top 3 Magos");

		ArrayList<Mago> top = sistema.getTop3Magos();

		int puesto = 1;

		for (Mago m : top) {

			System.out.println(puesto + ". " + m.getNombre() + " - " + m.calcularPuntuacion());

			puesto++;
		}
	}

	private void mostrarTodosHechizos() {

		System.out.println("Todos los hechizos");

		for (Hechizo h : sistema.getCatalogoHechizos()) {

			System.out.println(h.getNombre() + " (" + h.getTipo() + ")");
		}
	}

	private void mostrarTodosMagos() {

		System.out.println("Todos los magos");

		for (Mago m : sistema.getMagos()) {

			System.out.println(m.getNombre());
		}
	}

	private void mostrarHechizosConPuntaje() {

		System.out.println("Hechizos con su puntaje");

		for (Hechizo h : sistema.getCatalogoHechizos()) {

			System.out.println(h.getNombre() + " -> " + h.calcularPuntuacion());
		}
	}

	private void mostrarMagosConPuntaje() {

		System.out.println("Magos con su puntacion");

		for (Mago m : sistema.getMagos()) {

			System.out.println(m.getNombre() + " -> " + m.calcularPuntuacion());
		}
	}
}