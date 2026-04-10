package Ejercicio10;

import java.util.Scanner;

public class Ejercicio10 {

	static Scanner entrada = new Scanner(System.in);

	static int datos;
	static double precio;
	static String nombre;

	public static void main(String[] args) {
		pedirDatos();
		imprimirEtiqueta(nombre, precio);

	}

	private static void imprimirEtiqueta(String nombre, double precio) {
		System.out.println("El nombre es: " + nombre);
		System.out.println("El precio es: " + precio);
	}

	private static void pedirDatos() {
		System.out.println("Ingrese su nombre: ");
		nombre = entrada.nextLine();

		while (nombre.isBlank())  {
			System.err.println("Debe ingresar un nombre. Intente de nuevo");
			nombre = entrada.nextLine();
		}

		System.out.println("Ingrese el precio de la prenda: ");
		precio = entrada.nextDouble();

		while (precio <= 0) {
			System.err.println("INCORRECTO, ingresa algo");
			precio = entrada.nextDouble();
		}
		
		
	}

}
