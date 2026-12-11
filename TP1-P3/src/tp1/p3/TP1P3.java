package tp1.p3;

import java.util.Scanner;

public class TP1P3 {

    public static double pedirRadio() {
        double radio = 0;
        Boolean salir = false;
        Scanner keyboard = new Scanner(System.in);

        while (!salir) {
            System.out.printf("Ingrese el radio: ");

            if (!keyboard.hasNextDouble() || !keyboard.hasNext()) {
                System.out.println("Error: debe ingresar un número entero o decimal.");
                keyboard.next();
            } else {
                radio = keyboard.nextDouble();

                if (radio >= 0) {
                    salir = true;
                } else {
                    System.out.println("El número ingresado debe ser positivo,");
                }
            }
        }

        return radio;
    }

    public static void main(String[] args) {
        Circunsferencia cir = new Circunsferencia();

        cir.setR(pedirRadio());

        System.out.printf("Circunsferencia: %.2f %n", cir.calcularPerimetro());

    }

}
