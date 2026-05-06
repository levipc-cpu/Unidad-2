package Ejercicio13;

import java.util.Scanner;

public class DecimosTercero {

	static Scanner entrada = new Scanner(System.in);
	int sumarVocales;

	public static void main(String[] args) {
		ContarVocales();
	}

	private static void ContarVocales() {
		String frase;
		do {
			System.out.print("Ingrese una frase: ");
			frase = entrada.nextLine();

			if (frase.isBlank()) {
				System.err.println("Error: No podés dejar la frase vacía.");
			}

		} while (frase.isBlank());

		int resultado = contarVocales(frase);

		System.out.println("La cantidad de vocales es: " + resultado);
	}

	public static int contarVocales(String frase) {
		frase = frase.toLowerCase();
		int contador = 0;

		for (int i = 0; i < frase.length(); i++) {
			char c = frase.charAt(i);

			if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
				contador++;
			}
		}

		return contador;

	}

}
