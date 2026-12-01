package ejermerceria;

import java.util.Scanner;

public class EjerMerceria {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int cant = 0;
        String envio;
        double montoTotal;
//        String promocion;
        double descuento;
        double montoFinal;

        System.out.println("==== Mercería ===");
        System.out.printf("Ingrese la cantidad de Canutillos y Mostacillas a comprar: ");
        cant = keyboard.nextInt();

        System.out.printf("Ingrese el monto total de la compra: ");
        montoTotal = keyboard.nextDouble();

        if (cant < 5) {
            envio = "No se puede comprar menos de 5 productos.";
        } else if (cant <= 15) {
            envio = "El envío cuesta $10.";
        } else {
            envio = "El envío es gratis.";
        }

        System.out.println("La cantidad a comprar es: " + cant);
        System.out.println(envio);

        System.out.printf("Tienes: $%.2f%n", montoTotal);

        if (montoTotal < 100) {
            if (montoTotal <= 0){
                System.out.println("No puedes ingresar un valor negativo o cero.");
            }
            
            double montoFaltante = 100 - montoTotal;
            System.out.printf("Para acceder a la promoción más baja ($100 USD) necesitas: $%.2f%n", montoFaltante);
        } else if (montoTotal < 300) {
            descuento = montoTotal * 0.05;
            montoFinal = montoTotal - descuento;
            System.out.println("Posee un descuento del 5%");
            System.out.printf("$%.2f - $%.2f%n", montoTotal, descuento);
            System.out.printf("El monto total es: $%.2f%n", montoFinal);
        } else {
            descuento = montoTotal * 0.10;
            montoFinal = montoTotal - descuento;
            System.out.println("Posee un descuento del 10%");
            System.out.printf("$%.2f - $%.2f%n", montoTotal, descuento);
            System.out.printf("El monto total es: $%.2f%n", montoFinal);
        }

        keyboard.close();
    }

}
