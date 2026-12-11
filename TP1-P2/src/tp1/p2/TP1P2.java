package tp1.p2;

public class TP1P2 {

    public static void main(String[] args) {
        Multiplo mul = new Multiplo();

        System.out.printf("Min: %d, Max: %d, Multiplo: %d %n",
                mul.getMin(), mul.getMax(), mul.getMultiplo());
        
        mul.mostrarMultiplos();
    }

}
