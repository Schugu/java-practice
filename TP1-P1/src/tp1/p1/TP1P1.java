package tp1.p1;

public class TP1P1 {

    public static void main(String[] args) {
        Operador op = new Operador();

        System.out.println("A = " + op.getA());
        System.out.println("B = " + op.getB());

        op.suma();
        op.resta();
        op.multiplicacion();
        op.division();
        op.resto();

    }

}
