package holamundo;

import java.util.Scanner;

public class HolaMundo {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        double num1, num2, operation;

        System.out.println("Ingrese el primer número a operar: ");
        num1 = keyboard.nextDouble();

        System.out.println("Ingrese el segundo número a operar: ");
        num2 = keyboard.nextDouble();
        
        operation = num1 + num2;
        
        System.out.println("El resultado de la operación es: " + operation);

    }

}
