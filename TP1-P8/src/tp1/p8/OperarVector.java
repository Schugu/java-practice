package tp1.p8;

import java.util.Scanner;

public class OperarVector {

    private double[] notas = new double[TP1P8.Config.MAX_ELEM];

    public OperarVector() {
    }

    public OperarVector(double[] vector) {
        this.notas = vector;
    }

    public double[] getNotas() {
        return this.notas;
    }

    public double getPorIndice(int i) {
        return this.notas[i];
    }

    public void setNotas(double[] vector) {
        this.notas = vector;
    }

    private double ingresarNota(Scanner keyboard) {
        boolean salir = false;
        double nota = 0;

        while (!salir) {
            System.out.print("  Ingrese la nota: ");

            if (!keyboard.hasNextDouble()) {
                System.out.println("  [Error] Debe ingresar un número.");
                keyboard.next();
            } else {
                nota = keyboard.nextDouble();

                if (nota < 0) {
                    System.out.println("  [Error] Debe ingresar un número positivo.");
                } else {
                    salir = true;
                }
            }
        }

        return nota;
    }

    public void ingresarNotas() {
        Scanner keyboard = new Scanner(System.in);
        System.out.println("=== Carga de notas ===");
        System.out.println();

        for (int i = 0; i < this.notas.length; i++) {
            System.out.println("Alumno " + (i + 1) + ":");
            this.notas[i] = ingresarNota(keyboard);
        }
    }

    public void mostrarNotas() {
        System.out.println();
        System.out.println("=== Notas ingresadas ===");
        for (int i = 0; i < this.notas.length; i++) {
            System.out.printf("Alumno %d: %.2f", (i + 1), this.notas[i]);
            if (i < this.notas.length - 1) {
                System.out.print("\t");
            }
        }
        System.out.println();
    }

    public double calcularPromedio () {
        double total = 0;
        
        for (int i = 0; i < this.notas.length; i++){
            total += this.notas[i];
        }
        
        return total / this.notas.length;
    }
    
    public int calcularMayor() {
        double mayor = this.notas[0];
        int indice = 0;

        for (int i = 0; i < this.notas.length; i++) {
            if (this.notas[i] > mayor) {
                mayor = this.notas[i];
                indice = i;
            }
        }

        return indice;

    }

}
