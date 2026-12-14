package tp1.p6;

import java.util.Scanner;

public class TP1P6 {

    public static double ingresarValor(String key, Scanner keyboard) {
        boolean salir = false;
        double valor = 0;

        while (!salir) {
            System.out.printf("Ingrese el valor para %s: ", key);

            if (!keyboard.hasNextDouble()) {
                System.out.println("Eror: debe ingresar un número.");
                keyboard.next();
            } else {
                valor = keyboard.nextDouble();

                if (valor < 0) {
                    System.out.println("Error: debe ingresar un número positivo.");
                } else {
                    salir = true;
                }
            }
        }

        return valor;
    }

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        TrianguloRectangulo triRec = new TrianguloRectangulo();

        triRec.setHipotenusa(ingresarValor("Hipotenusa", keyboard));
        triRec.setCateto1(ingresarValor("Cateto 1", keyboard));
        triRec.setCateto2(ingresarValor("Cateto 2", keyboard));

        triRec.esTrianguloRectangulo();

    }

}
