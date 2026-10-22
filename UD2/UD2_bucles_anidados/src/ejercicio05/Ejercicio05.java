package ejercicio05;

public class Ejercicio05 {

	public static void main(String[] args) {
		Integer N = 5;

		for (int i = 0; i < N; i++) {
			
			for (int j = 0; j < N - i - 1; j++) {
				System.out.print(" ");
			}

			for (int x = 0; x <= i; x++) {
				System.out.print("*");
			}

			System.out.println("");
		}

	}

}
