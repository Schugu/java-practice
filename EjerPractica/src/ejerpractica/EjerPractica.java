package ejerpractica;

import java.util.Scanner;

public class EjerPractica {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int edad = 0;

        System.out.println("=== Programa de informe de hoorarios ===");
        System.out.println("Ingrese la edad del estudiante: ");
        edad = keyboard.nextInt();
        String horario;

        horario = switch (edad) {
            case 4, 5, 6 ->
                "Lunes y Miércoles de 16:00 hs y 17:00 hs";
            case 7, 8 ->
                "Martes y Jueves de 16:30 hs y 17:30 hs";
            case 9, 10 ->
                "Martes y Jueves de 17:30 hs y 19:00 hs";
            case 11, 12, 13 ->
                "Lunes y Miercoles de 17:00 hs y 18:30 hs";
            default ->
                "Edad ingresada incorrecta.";
        };

        System.out.printf("El horario para el alumno de: %d años es: %s %n", edad, horario);
    }

}
