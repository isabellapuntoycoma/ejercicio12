package Ejercicio11;

import java.util.Scanner;

public class Ejercicio11 {

	static double saldoActual = 1000;
	static double saldoRetirado = 0;
	static double respuestaDeposito = 0;
	static double resta = 0;
	static int opcion = 0;

	static Scanner entrada = new Scanner(System.in);

	public static void main(String[] args) {
		mostrarMenu();

	}

	private static void mostrarMenu() {
	

		do {
			System.out.println("\nIngrese una opción de este menú: ");
			System.out.println("---menú---");
			System.out.println("1- Ver saldo actual 💰");
			System.out.println("2- Depositar dinero 📥");
			System.out.println("3- Retirar dinero 📤");
			System.out.println("4- Salir 🚪");

			opcion = entrada.nextInt();
			switch (opcion) {

			case 1:
				System.out.println("Ver saldo actual 💰");
				verSaldo();
				break;

			case 2:
				System.out.println("Depositar dinero 📥");
				depositarDinero();
				break;

			case 3:
				System.out.println("Retirar dinero 📤");
				retirarDinero();
				break;

			case 4:
				System.out.println("Salir 🚪");
				System.out.println("Saliendo del programa...");
				break;

			default:
				System.err.println("Error. Vuelva a ingresar");
				opcion = entrada.nextInt();
				break;
			}
		} while (opcion != 4);

	}

	private static void retirarDinero() {
		System.out.println("¿Cuanto quiere retirar? :3");
		saldoRetirado = entrada.nextDouble();

		if (saldoActual > saldoRetirado) {
			System.out.println("Retiro exitoso 🔥");

			resta = saldoActual - saldoRetirado;

			System.out.println("Retiro $" + saldoRetirado + " y su saldo es de $" + resta);

		}

		else {
			System.err.println("El monto no puede ser retirado 😭");

		}

	}

	private static void depositarDinero() {
		System.out.println("¿Cuanto queres depositar? :3");
		respuestaDeposito = entrada.nextDouble();

		while (respuestaDeposito <= 0) {
			System.err.println("INCORRECTO. Intente de nuevo");
			respuestaDeposito = entrada.nextDouble();
		}
		saldoActual = respuestaDeposito + saldoActual;

		System.out.println("Su saldo en total es: $" + saldoActual);

	}

	private static void verSaldo() {
		System.out.println("Tu saldo es :3 : $" + saldoActual);
	}
}
