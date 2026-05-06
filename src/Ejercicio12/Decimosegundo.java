package Ejercicio12;

import java.util.Scanner;

public class Decimosegundo {
	 static Scanner entrada = new Scanner(System.in);

	    public static double obtenerParteFraccionaria(double numero) {
	        int parteEntera = (int) numero;
	        return numero - parteEntera;
	    }

	    public static void main(String[] args) {

	        String input;

	      
	        do {
	            System.out.print("Ingrese un número decimal: ");
	            input = entrada.nextLine();

	            if (input.isBlank()) {
	                System.err.println("Error: No podés dejar el número vacío. Inténtalo de nuevo.");
	            }

	        } while (input.isBlank());

	      
	        double numero = Double.parseDouble(input);

	        double resultado = obtenerParteFraccionaria(numero);

	        System.out.println("Parte fraccionaria: " + resultado);
	    }
	}