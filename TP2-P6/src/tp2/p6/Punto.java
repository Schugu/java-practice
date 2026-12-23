package tp2.p6;

public class Punto {

    private double x;
    private double y;

    public Punto() {
        this.x = 0;
        this.y = 0;
    }

    public Punto(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public void desplazar(double dx, double dy) {
        this.x = x + dx;
        this.y = y + dy;
    }

    public String cordenadas() {
        return "(" + this.x + ", " + this.y + ")";
    }

    public void mostrarCordenadas() {
        System.out.println(cordenadas());
    }

    public void mostrar() {
        System.out.printf("Punto. X:%.1f; Y:%.1f %n", this.x, this.y);
    }
}
