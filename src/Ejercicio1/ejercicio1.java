
package Ejercicio1;

import java.util.Scanner;

public class ejercicio1 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner (System.in);	
		
		System.out.println("diga su nombre gamer: ");
		String nombreGamer = entrada.next();
		
		System.out.println("Ingrese cantidad la cantidad de misiones completadas: ");
		int cantidadMisiones = entrada.nextInt();
	
		
		String nivelGamer;
		
		if (cantidadMisiones == 0) {
			// Novato
			nivelGamer= "Novato";
		} else if (cantidadMisiones >= 1 && cantidadMisiones <=5) {
			// Promesa
			nivelGamer = "principiante";
		} else if (cantidadMisiones >= 6 && cantidadMisiones <=15) {
			// Desarrollador Pro
			nivelGamer = "Desarrollador Pro";
		} else if (cantidadMisiones >= 16) { 
			// Dueño de Estudio
			nivelGamer = "Jugador veterano";
		} else {
			nivelGamer = "VALOR INCORRECTO";
		}
		
		System.out.println("nombreGamer: " + nombreGamer);
		System.out.println("cantidadMisiones: " + cantidadMisiones);
		System.out.println("nivelGamer: " + nivelGamer);
	
	
	
	}

}