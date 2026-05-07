package ejercicio7;

import java.util.Scanner;

public class SeptimoEjercicio {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		int CantiUnidad = 0;
		String producto;
		

		//producto nombre
		System.out.println("Ingrese tu nombre del producto");
		producto = entrada.nextLine();

		while (producto.isBlank()) {
			System.err.println("Error: El nombre del producto no puede quedar vacío. Inténtelo de nuevo:");
			producto = entrada.nextLine();

			}
		//unidad q llevo
		System.out.println("Ingrese cuanta unidad esta llevando por favor");
		CantiUnidad = entrada.nextInt();
		
		while (CantiUnidad < 0 || CantiUnidad > 100) {
			System.err.println("Error: Catidad no válida. Ingrese un valor entre 0 y 100:");
			CantiUnidad = entrada.nextInt();
		}
		//alerta de stack
		if (CantiUnidad<5) {
			System.err.println("Error: Catidad no válida. Ingrese un valor entre 0 y 100:");
			CantiUnidad = entrada.nextInt();
		} 
		
		//datos
		System.out.println("--- Datos registrados correctamente ---");
		System.out.println("Nombre del producto: " + producto);
		System.out.println("Cantidad de la unidad: " + CantiUnidad);
		
		
	}
}