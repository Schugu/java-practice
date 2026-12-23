package tp5.p5;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class Empleado {

    private String cuil;
    private String apellido;
    private String nombre;
    private long sueldoBasico;
    private int anioIngreso;

    public Empleado(String cuil, String apellido, String nombre, long sueldoBasico, int anioIngreso) {
        this.cuil = cuil;
        this.apellido = apellido;
        this.nombre = nombre;
        this.sueldoBasico = sueldoBasico;
        this.anioIngreso = anioIngreso;
    }

    public int antiguedad() {
        Calendar fechaHoy = new GregorianCalendar();
        int anioHoy = fechaHoy.get(Calendar.YEAR);
        return anioHoy - this.anioIngreso;
    }

    private double descuento() {
        double obraSocial = this.sueldoBasico * 0.02;
        double seguro = 1500;
        return obraSocial - seguro;
    }

    private double adicional() {
        double sueldo = this.sueldoBasico;
        double adicional = 0;

        if (sueldo < 2) {
            adicional = sueldo * 0.02;
        } else if (sueldo < 10) {
            adicional = sueldo * 0.04;
        } else {
            adicional = sueldo * 0.06;
        }

        return adicional;
    }

    public double sueldoNeto() {
        return this.sueldoBasico - descuento() + adicional();
    }

    public String nomYape() {
        return this.nombre + " " + this.apellido;
    }

    public String apeYnom() {
        return this.apellido + " " + this.nombre;
    }

    public void mostrar() {
        System.out.printf("Nombre y Apellido: %s %s %n", this.nombre, this.apellido);
        System.out.printf("CUIL: %s - Antiguedad: %d anios de servicio %n", this.cuil, antiguedad());
        System.out.printf("Sueldo neto: $%.2f %n", sueldoNeto());
    }

    public void mostrarLinea() {
        System.out.printf("%s %s %s ........... $%.2f %n", this.cuil, this.nombre, this.apellido, this.sueldoNeto());
    }
}
