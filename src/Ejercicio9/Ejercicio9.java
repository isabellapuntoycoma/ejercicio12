package Ejercicio9;

import java.util.Scanner;

public class Ejercicio9 {
static int puntajeIngresado;
static int puntajeMax = 0;
static int opcion;

	public static void main(String[] args) {
		
		mostrarMenu();
		
		Scanner entrada = new Scanner(System.in);
		

		do {
            System.out.println("---MENU---");
			System.out.println("Elija una opcion: (ingresa el numero 1, 2 o 3) ");
			System.out.println("1. Registrar puntaje");
			System.out.println("2. Mejor puntaje registrado");
			System.out.println("3. Salir");
             //acordate de la opcion para que ingrese el usuario
			
			opcion = entrada.nextInt();
			
			switch (opcion) {
			case 1:
				System.out.println("Ingrese el puntaje: ");
				puntajeIngresado = entrada.nextInt();
				
				if (puntajeIngresado > 500 || puntajeIngresado < 0) {
					System.err.println("El puntaje es invalido, vuelva a ingresar.");
					puntajeIngresado = entrada.nextInt();
					
				}
				if (puntajeIngresado > puntajeMax) {
					puntajeMax = puntajeIngresado;
					//el de la izquierda asigna al de la derecha
				}
				break;

			case 2:
				System.out.println("El puntaje maximo es: " + puntajeMax);
				break;
				
			case 3:
				System.out.println("Salida");
				break;

			default:
				System.out.println("Opcion incorrecta");
				break;
			}

		} while (opcion != 3 );
             
	}

	private static void mostrarMenu() {
		// TODO Auto-generated method stub
		
	}      

}
