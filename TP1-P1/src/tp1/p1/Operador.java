package tp1.p1;

public class Operador {

    private int a;
    private int b;

    public Operador() {
        this.a = 8;
        this.b = 3;
    }
    
    public Operador (int a, int b){
        this.a = a;
        this.b = b;
    }
    
    public int getA (){
        return this.a;
    }

    public int getB (){
        return this.b;
    }
    
    public void suma() {
        System.out.printf("Suma: %d + %d = %d %n", a, b, (a + b));
    }

    public void resta() {
        System.out.printf("Resta: %d - %d = %d %n", a, b, (a - b));
    }

    public void multiplicacion() {
        System.out.printf("Multiplicación: %d x %d = %d %n", a, b, (a * b));
    }

    public void division() {
        System.out.printf("División: %d / %d = %.2f %n", a, b, ((float) a / b));
    }
    
    public void resto() {
        System.out.printf("Resto: %d %% %d = %d %n", a, b, (a % b));
    }
}
