package ejercicio15;

public class Ejercicio15 {

	public static void main(String[] args) {
		Integer N = 5;

		for (int i = 0; i < N; i++) {
			for (int j = 0; j < N; j++) {
				if (j==i) {
					System.out.print("#");
				} else {
					System.out.print("*");

				}

			}
			System.out.println(" ");
		}

	}

}
