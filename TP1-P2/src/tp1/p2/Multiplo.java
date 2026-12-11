package tp1.p2;

public class Multiplo {

    private int min;
    private int max;
    private int multiplo;

    public Multiplo() {
        this.min = 42;
        this.max = 150;
        this.multiplo = 4;
    }

    public Multiplo(int min, int max, int multiplo) {
        this.min = min;
        this.max = max;
        this.multiplo = multiplo;
    }

    public int getMin() {
        return this.min;
    }

    public int getMax() {
        return this.max;
    }

    public int getMultiplo() {
        return this.multiplo;
    }

    public void mostrarMultiplos() {
        for (int i = min; i <= max; i++) {
            if ((i % multiplo) == 0) {
                System.out.println(i);
            }
        }
    }

}
