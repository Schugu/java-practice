package tp1.p3;

public class Circunsferencia {

    private double r;

    public void setR(double r) {
        this.r = r;
    }

    public double getR() {
        return this.r;
    }

    public Circunsferencia(double r) {
        this.r = r;
    }

    public Circunsferencia() {

    }

    public double calcularPerimetro() {
        return 2 * Math.PI * this.r;
    }

}
