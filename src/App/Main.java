package App;
// Angello Alexis Ponce Diaz. 220254860-0. Luis Guillermo Lanas Cuello. 219609620
import menu.MenuAdministrador;
import menu.MenuAnalista;
import sistema.Sistema;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		Sistema sistema = new Sistema("Magos.txt", "Hechizos.txt");

		MenuAdministrador admin = new MenuAdministrador(sistema, sc);

		MenuAnalista analista = new MenuAnalista(sistema, sc);

		int opcion = -1;

		while (opcion != 0) {

			System.out.println("¿A qué menú desea ingresar?");
			System.out.println("1) Menu Administrador");
			System.out.println("2) Menu Analista");
			System.out.println("0) Salir");

			opcion = sc.nextInt();

			switch (opcion) {

			case 1:
				admin.mostrarMenu();
				break;

			case 2:
				analista.mostrarMenu();
				break;

			case 0:
				System.out.println("Programa finalizado.");
				break;

			default:
				System.out.println("Opción inválida.");
			}
		}

		sc.close();
	}
}