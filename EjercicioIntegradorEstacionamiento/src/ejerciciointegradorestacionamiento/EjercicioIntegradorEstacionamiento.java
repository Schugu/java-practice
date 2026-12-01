package ejerciciointegradorestacionamiento;

import java.util.Scanner;

public class EjercicioIntegradorEstacionamiento {

    public static void printInfoParking() {
        System.out.println("Tipo de estacionamiento: ");
        System.out.println("1.Por hora ($3 USD / hora)");
        System.out.println("2.Media jornada ($15 USD + 5% descuento)");
        System.out.println("3.Jornada completa ($30 USD + 10% descuento)");
    }

    public static int preguntarHoras() {
        Scanner keyboard = new Scanner(System.in);
        boolean salir = false;
        int horas = 0;

        while (!salir) {
            System.out.print("Ingrese la cantidad de horas: ");

            if (!keyboard.hasNextInt()) {
                System.out.println("Error: debes ingresar un número entero válido.");
                keyboard.next();
            } else {
                horas = keyboard.nextInt();

                if (horas > 0 && horas <= 24) {
                    salir = true;
                } else {
                    System.out.println("Error: debes ingresar un número entero entre 1 y 24.");
                }
            }
        }

        return horas;
    }

    public static double calculatePriceParking(int parkingType) {
        return switch (parkingType) {
            case 1 ->
                (preguntarHoras() * 3.0);
            case 2 ->
                15.0 * 0.95;
            case 3 ->
                30.0 * 0.90;
            default ->
                0.0;
        };
    }

    public static double generatePrcieParking() {
        int parkingType = 0;
        Scanner keyboard = new Scanner(System.in);
        printInfoParking();
        boolean isCorrect = false;

        while (!isCorrect) {
            System.out.printf("Ingrese el tipo: ");

            if (!keyboard.hasNextInt()) {
                System.out.println("Error: debes ingresar un número entero.");
                keyboard.next();
            } else {
                parkingType = keyboard.nextInt();

                if (parkingType > 0 && parkingType < 4) {
                    isCorrect = true;
                } else {
                    System.out.println("Erorr: debes ingresar una opción válida.");
                }
            }
        }

        return calculatePriceParking(parkingType);
    }

    public static void main(String[] args) {
        /*
        Ejercicio: Estacionamiento
        Un administrador de un estacionamiento necesita un programa que permita
        calcular el total a pagar de varios clientes que utilizan el servicio.
        
        El programa debe solicitar por teclado dos datos
            - La patente del vehiculo
            - El tipo de estacionamiento
        
        Los tipos de estacionamiento disponibles son 3: 
            - Por hora (cuyo valor es de $3 USD por hora)
            - Media jornada (cuyo valor total es de $15 USD y posee %5 de descuento)
            - Jornada completa (cuyo valro-fijo es de $30 USD y posee 10% de descuento)
        
        El programa debe calcular el monto a pagar para cada cliente en función
        del tipo de estacionamiento seleccionado. La carga de datos debe continuar
        hasta que el usuario ingrese la palabra "FIN" en lugar de la patente.
         */

        Scanner keyboard = new Scanner(System.in);
        String licencePlate = "";

        while (!licencePlate.equalsIgnoreCase("FIN")) {
            if (!licencePlate.equals("")) {
                double finalPrice = generatePrcieParking();
                System.out.printf("%n%n === Resúmen ===%n");
                System.out.println("Patente: " + licencePlate);
                System.out.printf("El valor del estacionamiento es: %.2f%n%n", finalPrice);
            }

            System.out.printf("Ingrese la patente del vehículo: ");
            licencePlate = keyboard.nextLine();
        }
        preguntarHoras();

    }

}
