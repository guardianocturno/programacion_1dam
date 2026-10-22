package ejercicio14;

public class Ejercicio14 {

	public static void main(String[] args) {
		Integer Filas = 6;

		Integer Columnas = 8;

		for (int i = 0; i < Filas; i++) {
			for (int j = 0; j < Columnas; j++) {
				if (i >= (Filas/2)) {
					System.out.print("#");
				} else {
					System.out.print("*");

				}

			}
			System.out.println(" ");
		}

	}

}
