package Ejercicio15;

import java.util.Scanner;

public class DecimoQuinto {
	static Scanner entrada = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("====(=BIENVENIDO ALUMNO=)====");
		double nota1 = IngresarNotas();
		double nota2 = IngresarNotas();
		double nota3 = IngresarNotas();

		double promedio = CalcularPromedio(nota1, nota2, nota3);

		String estado = DeterminarEstado(promedio);
		MostrarResultados(promedio, estado);

	}

	public static double IngresarNotas() {

		System.out.println("Ingrese las notas:");

		return entrada.nextDouble();

	}

	public static double CalcularPromedio(double n1, double n2, double n3) {

		return (n1 + n2 + n3) / 3;

	}

	public static String DeterminarEstado(double promedio) {
		if (promedio >= 6) {
			return "👑APROBADO👑";
		} else {
			return "❌DESAPROBADO❌";
		}
	}

	public static double MostrarResultados(double promedio, String estado) {
		System.out.println("Promedio :" + promedio);
		System.out.println("Estado :" + estado);
		return 0;

	}
}