package ejercicio09;

public class Ejercicio09 {

	public static void main(String[] args) {

		Integer N = 4;

		for (int i = 0; i < N; i++) {

			for (int s = N - 1; s > i; s--) {
				System.out.print(" ");
			}

			for (int j = 0; j < (i * 2 + 1); j++) {
				System.out.print("*");
			}

			System.out.println("");
		}

		
		
		
		for (int i = 1; i < N; i++) {

			for (int s = 0; s<i; s++) {
				System.out.print(" ");
			}

			for (int j = 2 * (N - i) - 1; j > 0; j--) {
				System.out.print("*");
			}

			System.out.println("");
		}

	}

}
