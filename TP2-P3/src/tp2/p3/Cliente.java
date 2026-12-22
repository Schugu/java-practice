
package tp2.p3;


public class Cliente {
    private String dni; 
    private String apellido;
    private String nombre;
    private double saldo;
    
    public Cliente (String dni, String apellido, String nombre, double saldo) {
        this.dni = dni;
        this.apellido = apellido;
        this.nombre = nombre;
        this.saldo = saldo;
    }
    
    public void mostrar() {
        System.out.printf("Nombre y Apellido: %s %s (%s)", this.nombre, this.apellido, this.dni);
        System.out.printf("Saldo: %.2f", this.saldo);
    }
    
    public void nuevoSaldo (double saldo) {
        this.saldo = saldo;
    }
    
    public void agregarSaldo (double saldo) {
        this.saldo += saldo;
    }
    
    public String apeYnom (){
        return this.apellido + " " + this.nombre;
    }
    
    public String nomYape (){
        return this.nombre + " " + this.apellido;
    }
    
    
        
}
