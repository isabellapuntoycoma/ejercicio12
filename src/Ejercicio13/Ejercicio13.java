package Ejercicio13;

import java.util.Scanner;

public class Ejercicio13 {
	
	static Scanner entrada = new Scanner(System.in);

	public static void main(String[] args) {
		String frase;
		
		System.out.println("Amiguito ingresa una frase y yoe cuento cuantas vocales tiene, ok? ✨💖🥺 ");
         frase = entrada.nextLine().toLowerCase();
 		
 		int cantidadCaracteres = frase.length() ;
 		int sumaVocales = 0;
 		
 		for (int i = 0; i < cantidadCaracteres ; i++) {
 			 
 			if ( frase.charAt( i ) == 'a' || 
 					frase.charAt( i ) == 'e' ||
 					frase.charAt( i ) == 'i'||
 					frase.charAt( i ) == 'o' ||
 					frase.charAt( i ) == 'u') {
 				sumaVocales++;
 			}
 			
 		}
 		
 		System.out.println("La cantidad de vocales es: " + sumaVocales);
 		

	}

}
