package Ejercicio12;

import java.util.Scanner;

public class Ejercicio12 {

	static Scanner entrada = new Scanner(System.in);

	public static void main(String[] args) {

		
		
		fraccionar( ingreso() );

	}

	public static double ingreso() {
		double valorIngresado = 0;
		System.out.println("Ingrese un numero decimal porfavor: ");
		valorIngresado = entrada.nextDouble();
		System.out.println("El numero ingresado es: " + valorIngresado);
		return valorIngresado;
	}

	public static void fraccionar(double valorIngresado ) {
		int valorIngresadoEntero;
		valorIngresadoEntero = (int) valorIngresado;
		double valorDecimal = valorIngresado - valorIngresadoEntero;

		System.out.println("Entera: " + valorIngresadoEntero);
		System.out.println("Decimal: " + valorDecimal);

		
	}
}
