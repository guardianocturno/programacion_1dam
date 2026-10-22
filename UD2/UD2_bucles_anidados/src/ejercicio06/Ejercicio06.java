package ejercicio06;

public class Ejercicio06 {

	public static void main(String[] args) {
		Integer N = 5;

		for (int i = N; i > 0; i--) {

			for (int s = 0; s < N - i; s++) {
				System.out.print(" ");
			}

			for (int x = 0; x < i; x++) {

				System.out.print("*");
			}

			System.out.println();
		}

	}

}
