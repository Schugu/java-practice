package tp1.p6;

public class TrianguloRectangulo {

    double hipotenusa;
    double cateto1;
    double cateto2;

    public TrianguloRectangulo() {

    }

    public TrianguloRectangulo(double h, double c1, double c2) {
        this.hipotenusa = h;
        this.cateto1 = c1;
        this.cateto2 = c2;
    }

    public double getHipotenusa() {
        return this.hipotenusa;
    }

    public double getCateto1() {
        return this.cateto1;
    }

    public double getCateto2() {
        return this.cateto2;
    }

    public void setHipotenusa(double h) {
        this.hipotenusa = h;
    }

    public void setCateto1(double c1) {
        this.cateto1 = c1;
    }

    public void setCateto2(double c2) {
        this.cateto2 = c2;
    }

    public void esTrianguloRectangulo() {
        double a = this.hipotenusa * this.hipotenusa;
        double b = (this.cateto1 * this.cateto1) + (this.cateto2 * this.cateto2);

        if (a == b) {
            System.out.println("Es un triangulo rectangulo.");
        } else {
            System.out.println("No es un triangulo rectangulo.");
        }

    }

}
