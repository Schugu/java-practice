package tp1.p5;

public class Ecuacion {

    private double a;
    private double b;
    private double c;

    public Ecuacion() {
    }

    public Ecuacion(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double getA() {
        return this.a;
    }

    public double getB() {
        return this.b;
    }

    public double getC() {
        return this.c;
    }

    public void setA(double a) {
        this.a = a;
    }

    public void setB(double b) {
        this.b = b;
    }

    public void setC(double c) {
        this.c = c;
    }

    public double calcularDelta(double a, double b, double c) {
        return ((b * b) - (4 * a * c));
    }

    public void calcularEcuacionSegundoGrado() {
        double a = this.a;
        double b = this.b;
        double c = this.c;

        double delta = calcularDelta(a, b, c);

        if (delta < 0) {
            System.out.println("Solución compleja: número imaginario.");
        }

        if (delta == 0) {
            double x = (-b / (2 * a));
            System.out.println("x1 = x2 = " + x);
        }

        if (delta > 0) {
            double x1 = ((-b + (Math.sqrt(delta))) / (2 * a));
            double x2 = ((-b - (Math.sqrt(delta))) / (2 * a));

            System.out.printf("x1 = %.2f; x2 = %.2f %n", x1, x2);
        }

    }
}
