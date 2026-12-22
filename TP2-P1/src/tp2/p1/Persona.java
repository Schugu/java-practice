package tp2.p1;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class Persona {

    private String nroDni;
    private String nombre;
    private String apellido;
    private int anioNacimiento;

    public Persona(String dni, String nombre, String apellido, int anioNacimiento) {
        this.nroDni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.anioNacimiento = anioNacimiento;
    }

    public String getDni() {
        return this.nroDni;
    }

    private void setDni(String dni) {
        this.nroDni = dni;
    }

    public String getNombre() {
        return this.nombre;
    }

    private void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return this.apellido;
    }

    private void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getAnioNacimiento() {
        return this.anioNacimiento;
    }

    private void setAnioNacimiento(int anio) {
        this.anioNacimiento = anio;
    }

    public int edad() {
        Calendar fechaHoy = new GregorianCalendar();
        int anioHoy = fechaHoy.get(Calendar.YEAR);
        return anioHoy - this.anioNacimiento;
    }

    public void mostrar() {
        System.out.printf("Nombre y Apellido: %s %s %n", this.nombre, this.apellido);
        System.out.printf("DNI: %s Edad: %d anios %n", this.nroDni, edad());
    }

}
