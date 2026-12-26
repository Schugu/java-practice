package tp3.p1;

public class Producto {

    private String codigo;
    private String rubro;
    private String descripcion;
    private double costo;
    private int stock;
    private double porcPtoRepo;
    private int existMinima;
    private Laboratorio lab;

    public Producto(String codigo, String rubro, String descripcion, double costo, double porcPtoRepo, int existMinima, Laboratorio lab) {
        this.codigo = codigo;
        this.rubro = rubro;
        this.descripcion = descripcion;
        this.costo = costo;
        this.stock = 0;
        this.porcPtoRepo = porcPtoRepo;
        this.existMinima = existMinima;
        this.lab = lab;
    }

    public Producto(String codigo, String rubro, String descripcion, double costo, Laboratorio lab) {
        this.codigo = codigo;
        this.rubro = rubro;
        this.descripcion = descripcion;
        this.costo = costo;
        this.stock = 0;
        this.lab = lab;
    }

    public void ajuste(int cant) {
        this.stock += cant;
    }

    public double precioLista() {
        return this.costo * 1.12;
    }

    public double precioContado() {
        return this.precioLista() * 0.95;
    }

    public double stockValorizado() {
        return this.stock * this.precioLista();
    }

    public void ajustarPtoRepo(double val) {
        this.porcPtoRepo = val;
    }

    public void ajustarExistMin(int val) {
        this.existMinima = val;
    }

    public void mostrar() {
        this.lab.mostrar();

        System.out.println("Rubro: " + this.rubro);
        System.out.println("Descripción: " + this.descripcion);
        System.out.printf("Precio Costo: $%.2f%n", this.costo);
        System.out.printf("Stock: %d - Stock Valorizado: $%.0f%n", this.stock, this.stockValorizado());
    }

    public void mostrarLinea() {
        System.out.printf("%s $%.2f $%.2f%n",
                this.descripcion, this.precioLista(), this.precioContado());
    }

}
