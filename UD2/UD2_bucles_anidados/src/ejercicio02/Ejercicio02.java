package ejercicio02;
import java.util.Scanner;
public class Ejercicio02 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		Integer fila = 4;
		Integer columna = 7;

		for (int i = 1; i <= fila; i++) {

			for (int x = 1; x <= columna; x++) {
				
				if (i==1 || i==fila || x==1 || x==columna) {
						System.out.print("*");
				}else {
					System.out.print(" ");}
				
			}
			System.out.println("");
		}
		
		
		
		sc.close();
		
		
	}

}
