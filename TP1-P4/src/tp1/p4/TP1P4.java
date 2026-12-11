package tp1.p4;

import java.util.Scanner;

public class TP1P4 {

    public static double ingresarDato(char x, Scanner keyboard) {
        double n = 0;
        Boolean salir = false;

        while (!salir) {
            System.out.printf("Ingrese el número para %c: ", x);

            if (!keyboard.hasNextDouble()) {
                System.out.println("Error: debes ingresar un número.");
                keyboard.next();
            } else {
                n = keyboard.nextDouble();

                if (n <= 0) {
                    System.out.println("Error: el número debe ser mayor a 0.");
                } else {
                    salir = true;
                }
            }

        }

        return n;
    }

    public static void ingresarTriangulo(Triangulo tri) {
        boolean valido = false;
        Scanner keyboard = new Scanner(System.in);

        while (!valido) {
            System.out.println("Ingrese los valores del triangulo: ");
            tri.setA(ingresarDato('a', keyboard));
            tri.setB(ingresarDato('b', keyboard));
            tri.setC(ingresarDato('c', keyboard));

            valido = tri.verifTriangulo();

            if (!valido) {
                System.out.println("Error: los lados no forman un triángulo válido. Intente nuevamente.");
            }
        }

    }

    public static void main(String[] args) {
        Triangulo tri = new Triangulo();

        ingresarTriangulo(tri);

        System.out.printf("Semiperimetro: %.2f %n", tri.calcularSemiperimetro());
        System.out.printf("Area: %.2f %n", tri.calcularArea());

    }

}
