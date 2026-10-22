package ejercicio13;

public class Ejercicio13 {

	public static void main(String[] args) {
		Integer Filas = 5;

		Integer Columnas = 8;

		for (int i = 0; i < Filas; i++) {
			for (int j = 0; j < Columnas; j++) {
				if (j >= (Columnas/2)) {
					System.out.print("#");
				} else {
					System.out.print("*");

				}

			}
			System.out.println(" ");
		}

	}

}
