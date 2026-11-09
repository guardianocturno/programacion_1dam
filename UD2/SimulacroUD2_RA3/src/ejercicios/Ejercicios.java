package ejercicios;

import java.util.ArrayList;
import java.util.List;


import utiles.Utiles;

public class Ejercicios {

	public static Integer precioEntrada(Integer edad, String dia, Boolean socio) {

	    Integer precio = 0;
	    Integer descuento = 0;

	    switch (dia) {
	    case "LUNES":
	        precio = 8;
	        break;
	    case "MARTES":
	        precio = 8;
	        break;
	    case "MIERCOLES":
	        precio = 8;
	        break;
	    case "JUEVES":
	        precio = 8;
	        break;
	    case "VIERNES":
	        precio = 10;
	        break;
	    case "SABADO":
	        precio = 12;
	        break;
	    case "DOMINGO":
	        precio = 12;
	        break;
	    default:
	        precio = -1;
	        break;
	    }

	    if (precio == -1 || edad == -1) {
	        precio = -1;
	        return precio;
	    } else if (edad < 12 || edad > 65) {
	        descuento += 3;
	        if (socio == true) {
	            descuento += 2;
	        }
	    }

	    precio -= descuento;

	    return precio;
	}
	
	public static void dibujarZ(Integer lado) {

	    for (int f = 0; f < lado; f++) {
	        for (int c = 0; c < lado; c++) {
	            if (f == 0 || f == lado - 1 || f + c == lado - 1) {
	                System.out.print("*");
	            } else {
	                System.out.print(" ");
	            }
	        }
	        System.out.println(" ");
	    }

	}
	
	public static Integer sumaPrimerosEspeciales(Integer inicio, Integer fin, Integer cantidad) {

	    Integer suma = 0;

	    Integer contador = 1;

	    if (inicio > fin || cantidad <= 0) {
	        return suma;
	    } else {
	        for (int i = inicio; i < fin; i++) {

	            if (contador <= cantidad) {
	                if (i != 1 && Utiles.esPerfecto(i) || i != 1 && Utiles.esPrimo(i)) {
	                    suma += i;
	                    contador++;
	                }
	            } else {
	                break;
	            }
	        }
	    }

	    if (contador == 0) {
	        suma = 0;
	    }

	    return suma;
	}
	
	public static Integer factorialConSaltos(Integer numero, Integer salto) {
	    Integer res = 1;

	    if (numero <= 0) {
	        res = 1;
	    } else {
	        res = numero * factorialConSaltos(numero - salto, salto);
	    }

	    return res;
	}

	public static Integer contarPicos(List<Integer> alturas, Integer diferenciaMinima) {

	    Integer picos = 0;

	    if (alturas.size() > 2) {
	        for (int i = 1; i < alturas.size() - 1; i++) {
	            if (alturas.get(i) - alturas.get(i - 1) >= diferenciaMinima && alturas.get(i) - alturas.get(i + 1) >= diferenciaMinima) {
	                picos++;
	            }
	        }
	    }

	    return picos;
	}

	public static Integer primeraPosicionSumaCifras(List<Integer> numeros, Integer sumaObjetivo) {
		
		Integer i=0;
		
		while(i<numeros.size()) {
			
			Integer centenas=numeros.get(i)/100;
			Integer decenas=(numeros.get(i)/10)%10;
			Integer unidades=numeros.get(i)%10;
			
			if (centenas+decenas+unidades==sumaObjetivo) {
				return i;
			}else {
				i++;
			}
		}
		
		i=-1;
		
		return i;
	}
	
	
	
	
	public static Integer countNonOverlappingPairs(List<Integer> numbers) {
	    int count = 0;
	    int i = 0;
	    while (i < numbers.size() - 1) {
	        int first = numbers.get(i);
	        int second = numbers.get(i + 1);
	        if ((first + second) % 5 == 0) {
	            count++;
	            i += 2; // Avanzamos dos posiciones para saltar ambos números
	        } else {
	            i++; // Solo avanzamos una posición si no es un par válido
	        }
	    }
	    return count;
	}


}
