package ejercicio08;

public class ejercicio08 {

	public static void main(String[] args) {
		Integer N = 5;

		for (int i=0;i<N;i++) {
			
			for (int s = 0; s < i; s++) {
				System.out.print(" ");
			}
			
			for (int x = 2 * (N - i) - 1; x > 0 ; x--) {
				System.out.print("*");
			}
			
			System.out.println();
		}

	}

}
