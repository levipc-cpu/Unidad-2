package Ejercicio11;

import java.util.Scanner;

public class Undécimo {
	static double saldo = 1000; 
	static int opcion = 0;
	static Scanner entrada = new Scanner(System.in);
	public static void main(String[] args) {
		int opcion;
		do {
            mostrarMenu();
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    verSaldo();
                    break;
                case 2:
                    depositarDinero();
                    break;
                case 3:
                    retirarDinero();
                    break;
                case 4:
                    System.out.println("Gracias. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida, reintente.");
            }
        } while (opcion != 4);
    }
	private static void mostrarMenu() {
		System.out.println("============MENU=============");
		System.out.println("1-Ver saldo actual 💰");
		System.out.println("2-Depositar dinero 📥");
		System.out.println("3-Retirar dinero 📤");
		System.out.println("4-Salir 🚪");
		
	
	}
	private static void verSaldo() {
		System.out.println("Tu saldo es de "+ saldo);
		
	}
	private static void depositarDinero() {
		System.out.println("Que monto deseas ingresar :");
		double monto = entrada.nextInt();
		if (monto>0) {
			saldo += monto;
			System.out.println("El deposito a sido existoso");
			
		}
		else {
			System.out.println("Incorrecto el depositado tiene que ser positivo");
		}
		}
	
	private static void retirarDinero() {
		System.out.println("Cuanto dinero deseas retirar :");
		double monto = entrada.nextInt();
		if (monto <= 0) {
			System.out.println("Error,El monto no tiene que ser negativo");
		}
	
		else if(monto>saldo){
			System.out.println("Error, Fondos insuficientes. saldo actual"+saldo);
			
			
		}
		else {
			saldo-=monto;
			System.out.println("La retirada de dinero a sido exitoso");
		}
		}

}
