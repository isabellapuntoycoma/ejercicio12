package ejercicio15;

import java.util.Scanner;

public class ejercicio15 {

	static Scanner entrada = new Scanner(System.in);
	static double nota1 = 0;
	static double promedio = 0;
	static double nota2 = 0;
	static double nota3 = 0;
	static String respuesta;

	public static void main(String[] args) {

		nota1 = ingreso();
		nota2 = ingreso();
		nota3 = ingreso();
		calculo();
		System.out.println(logica(promedio));
		salida(promedio);

	}

	private static void salida(double promedio ) {
		
		System.out.println("Tu promedio es: " + promedio);
		System.err.println("*FIN DEL PROGRAMA*");

	}

	private static String logica(double promedio) {

		if (promedio >= 6 && promedio <= 10) {

			return "¡¡APROBADO!! 🎉🎊🥂 ";
		} else if (promedio <= 5 && promedio >= 0) {
			System.out.println();
			return "¡¡DESAPROBADO!! 🎉🎊🥂";
		} else {
			return "Promedio inválido";
		}

	}

	private static double calculo() {

		promedio = (nota1 + nota2 + nota3) / 3;

		return promedio;

	}

	private static double ingreso() {

		System.out.println("-- PROMEDIO: 3 notas --");
		System.out.println("Ingrese su calificacion: ");

		return entrada.nextDouble();
	}

}
