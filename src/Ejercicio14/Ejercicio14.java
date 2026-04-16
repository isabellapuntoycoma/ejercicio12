package Ejercicio14;

import java.util.Scanner;

public class Ejercicio14 {

	static double monto = 0;
	static double calculoDescuento = 0;
	static double resultado = 0;

	static Scanner entrada = new Scanner(System.in);

	public static void main(String[] args) {

		costo();
		calculoDescuento();

	}

	private static double calculoDescuento() {
		{
			if (monto <= 15000 && monto > 0) {

				System.out.println("NO hay descuento! :C");

			} else if (monto > 15000) {
				System.out.println("Hay descuento ✨⭐🌟💫");

				double resultado = monto - (monto * 0.10);

				System.out.println("--- PRECIO ---");
				System.out.println("Resultado con 10% de descuento: " + resultado);

			}
		}

		return calculoDescuento;
	}

	private static double costo() {
		System.out.println("Holiss :3. Ingrese el monto del costo del super 😋");
		monto = entrada.nextDouble();
		while (monto < 0) {
			System.out.println("Ingreso invalido ;( volve a intentar");
			monto = entrada.nextDouble();
		}

		return monto;
	}

}
