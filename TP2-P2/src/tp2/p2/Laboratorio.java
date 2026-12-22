package tp2.p2;

public class Laboratorio {

    private String nombre;
    private String domicilio;
    private String telefono;
    private int compraMinima;
    private int diaEntrega;

    // Constructor
    public Laboratorio(String nombre, String domicilio, String telefono, int compraMinima, int diaEntrega) {
        this.nombre = nombre;
        this.domicilio = domicilio;
        this.telefono = telefono;
        this.compraMinima = compraMinima;
        this.diaEntrega = diaEntrega;
    }

    // Getters
    public String getNombre() {
        return this.nombre;
    }

    public String getDomicilio() {
        return this.domicilio;
    }

    public String getTelefono() {
        return this.telefono;
    }

    public int getCompraMinima() {
        return this.compraMinima;
    }

    public int getDiaEntrega() {
        return this.diaEntrega;
    }

    // Setters
    private void setNombre(String nombre) {
        this.nombre = nombre;
    }

    private void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

    private void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    private void setCompraMinima(int compraMinima) {
        this.compraMinima = compraMinima;
    }

    private void setDiaEntrega(int diaEntrega) {
        this.diaEntrega = diaEntrega;
    }

    public void mostrar() {
        System.out.printf("Laboratorio: %s %n", this.nombre);
        System.out.printf("Domicilio: %s - Telefono: %s %n", this.domicilio, this.telefono);
    }
}
