package ejercicio10;

public class Ejercicio10 {

	public static void main(String[] args) {
		
		Integer Filas=5;
		
		Integer Columnas=8;
		
		for (int i = 0; i < Filas; i++) {
			for (int j = 0; j < Columnas; j++) {
				if (i%2!=0) {
					System.out.print("#");
				}else {
					System.out.print("*");

				}
				
			}
			System.out.println(" ");
		}

		
	}

}
