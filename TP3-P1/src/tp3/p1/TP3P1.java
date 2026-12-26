package tp3.p1;

public class TP3P1 {

    public static void main(String[] args) {
        Laboratorio lab = new Laboratorio("Colgate S.A.", "Scalabrini Ortiz 5524", " 54-11 -4239-8447", 1000, 1);
    
        Producto prod = new Producto("A321", "Perfumería", "Jabón Deluxe",  5.25, lab);
        
        prod.ajuste(500);
        
        prod.mostrar();
        prod.mostrarLinea();
    
    
    
    }

}
