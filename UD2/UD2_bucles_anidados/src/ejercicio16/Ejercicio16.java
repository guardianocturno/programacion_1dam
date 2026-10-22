package ejercicio16;

public class Ejercicio16 {

	public static void main(String[] args) {
		Integer N = 7;

		for (int i = 0; i < N; i++) {
			for (int j = 0; j < N; j++) {
				if (j==i || j+i==N-1 ) {
					System.out.print("#");
				} else {
					System.out.print(".");

				}

			}
			System.out.println(" ");
		}

	}

}
