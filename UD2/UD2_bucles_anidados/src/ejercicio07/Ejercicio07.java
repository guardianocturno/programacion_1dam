package ejercicio07;

public class Ejercicio07 {

	public static void main(String[] args) {

		Integer N = 5;

		for (int i = 0; i < N; i++) {

			for (int s = N - i - 1; s > 0; s--) {
				System.out.print(" ");
			}

			for (int x = 0; x < (2 * i + 1); x++) {
				System.out.print("*");
			}

			System.out.println("");
		}

	}

}
