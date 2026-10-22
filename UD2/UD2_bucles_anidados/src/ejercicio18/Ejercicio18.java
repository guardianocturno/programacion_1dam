package ejercicio18;

import java.util.Scanner;

public class Ejercicio18 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Integer N = sc.nextInt();
		Integer N2 = N + N - 1;
		Integer N3 = N2 - 1;

		for (int i = 0; i < N2; i++) {
			for (int j = 0; j < N2; j++) {

				// Dividimos el problema en 2, la mitad superior del reloj y la parte inferior

				// Aqui vamos por la parte superior
				if (i <= N3 / 2) {
					// Si j<i crea los espacios a la izquierda, y j + i > N3 crea los espacios a la
					// derecha
					if (j < i || j + i > N3) {
						System.out.print(" ");
					} else {
						System.out.print("*");
					}
					// Aqui vamos por la parte infereior
				} else if (i > N3 / 2) {
					// Si j+i<N· crea los espacios a la izquierda, y i<j crea los espacios a la
					// derecha
					if (j + i < N3 || i < j) {
						System.out.print(" ");
					} else {
						System.out.print("*");
					}
				}

			}
			System.out.println("");
		}

		sc.close();
	}

}