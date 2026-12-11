package tp1.p4;

public class Triangulo {

    private double a;
    private double b;
    private double c;

    public Triangulo() {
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

    public double calcularSemiperimetro() {
        return (this.a + this.b + this.c) / 2;
    }

    public double calcularArea() {
        double s = calcularSemiperimetro();

        return Math.sqrt(s * (s - this.a) * (s - this.b) * (s - this.c));
    }

    public boolean verifTriangulo() {
        double a = this.a;
        double b = this.b;
        double c = this.c;

        if ((a <= 0) || (b <= 0) || (c <= 0)) {
            return false;
        }

        if ((a + b) <= c || (a + c) <= b || (b + c) <= a) {
            return false;
        }

        return true;
    }
}
