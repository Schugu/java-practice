package tp1.p5;

import java.util.Scanner;

public class TP1P5 {

    public static double ingresarValor(char x, Scanner keyboard) {
        boolean salir = false;
        double n = 0;

        while (!salir) {
            System.out.printf("Ingrese el valor para %c: ", x);

            if (!keyboard.hasNextDouble()) {
                System.out.println("Error: debes ingresar un número.");
                keyboard.next();
            } else {
                n = keyboard.nextDouble();
                salir = true;
            }
        }

        return n;
    }

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        Ecuacion ecu = new Ecuacion(); 

        System.out.println("Ingrese los valores para la ecuacion de segundo grado");
        ecu.setA(ingresarValor('a', keyboard));
        ecu.setB(ingresarValor('b', keyboard));
        ecu.setC(ingresarValor('c', keyboard));

        System.out.println("Resultado: ");
        ecu.calcularEcuacionSegundoGrado();

    }

}
