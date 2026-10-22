package ejercicio12;

public class Ejercicio12 {

	public static void main(String[] args) {
		Integer Filas = 5;

		Integer Columnas = 8;

		for (int i = 0; i < Filas; i++) {
			for (int j = 0; j < Columnas; j++) {
				
				if (i%2!=0) {
					if (j % 2 == 0 ) {
						System.out.print("#");
					} else {
						System.out.print("*");
					}
				} else {
					if (j % 2 != 0 ) {
						System.out.print("#");
					} else {
						System.out.print("*");
						}


				}
				
				
				
				
				
				
				

			}
			System.out.println(" ");
		}
	}

}
