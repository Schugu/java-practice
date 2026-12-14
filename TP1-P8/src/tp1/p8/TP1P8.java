package tp1.p8;

public class TP1P8 {

    public static class Config {

        public static final int MAX_ELEM = 5;
    }

    public static void main(String[] args) {
        OperarVector vector = new OperarVector();

        vector.ingresarNotas();
        vector.mostrarNotas();

        System.out.println();
        System.out.println("=== Resultados ===");
        System.out.printf("Promedio:      %.2f%n", vector.calcularPromedio());
        System.out.printf("Nota más alta: %.2f%n", vector.getPorIndice(vector.calcularMayor()));
    }

}
