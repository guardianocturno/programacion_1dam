package retoFinal;
import java.util.Scanner;

public class RetoFinal {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- MENÚ DE FIGURAS ---");
            System.out.println("1. Figura 1 (Reloj de arena)");
            System.out.println("2. Figura 2 (Triángulo de números)");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");
            
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    int dimension1;
                    // Bucle para comprobar que la dimensión es positiva
                    do {
                        System.out.print("Introduce la dimensión (N) para el Reloj de arena (debe ser mayor que 0): ");
                        dimension1 = scanner.nextInt();
                        if (dimension1 <= 0) {
                            System.out.println("Error: La dimensión introducida no es válida. Debe ser positiva.");
                        }
                    } while (dimension1 <= 0);

                    // Lógica de la Figura 1 (Reloj de arena)
                    int N2 = dimension1 + dimension1 - 1;
                    int N3 = N2 - 1;

                    for (int i = 0; i < N2; i++) {
                        for (int j = 0; j < N2; j++) {
                            // Dividimos el problema en 2, la mitad superior del reloj y la parte inferior
                            
                            // Aquí vamos por la parte superior
                            if (i <= N3 / 2) {
                                // Si j<i crea los espacios a la izquierda, y j + i > N3 crea los espacios a la derecha
                                if (j < i || j + i > N3) {
                                    System.out.print(" ");
                                } else {
                                    System.out.print("*");
                                }
                            // Aquí vamos por la parte inferior
                            } else if (i > N3 / 2) {
                                // Si j+i<N3 crea los espacios a la izquierda, y i<j crea los espacios a la derecha
                                if (j + i < N3 || i < j) {
                                    System.out.print(" ");
                                } else {
                                    System.out.print("*");
                                }
                            }
                        }
                        System.out.println("");
                    }
                    break;

                case 2:
                    int dimension2;
                    // Bucle para comprobar que la dimensión es positiva
                    do {
                        System.out.print("Introduce la dimensión (N) para el Triángulo de números (debe ser mayor que 0): ");
                        dimension2 = scanner.nextInt();
                        if (dimension2 <= 0) {
                            System.out.println("Error: La dimensión introducida no es válida. Debe ser positiva.");
                        }
                    } while (dimension2 <= 0);

                    // Lógica de la Figura 2 (Triángulo de números)
                    for (int i = 1; i <= dimension2; i++) {
                        for (int j = 1; j <= i; j++) {
                            System.out.print(j);
                        }
                        System.out.println(" ");
                    }
                    break;

                case 3:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción no válida. Por favor, elige 1, 2 o 3.");
            }
        } while (opcion != 3);

        scanner.close();
    }
}







