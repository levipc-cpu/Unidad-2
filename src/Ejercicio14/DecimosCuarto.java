package Ejercicio14;

import java.util.Scanner;

public class DecimosCuarto {
	
	static Scanner entrada = new Scanner(System.in);
	
	public static void main(String[] args) {
        double montoIngresado = ingresoDato();
        double precioFinal = calculo(montoIngresado);
        System.out.println("El precio final es: " + precioFinal);
    }
    public static double calculo(double monto) {
        double descuento = 0.10, calculo, precioFinal = 0;
        
        if (monto >= 15000 && monto > 0) {
            calculo = monto * descuento;
            precioFinal = monto - calculo;
        } else {
            precioFinal = monto;
        }
        return precioFinal;
        
    }
    
    public static double ingresoDato() {
        System.out.print("Ingrese el monto a pagar:");
        return entrada.nextDouble();
        
        
    }

}