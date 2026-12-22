/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp4.p4;

/**
 *
 * @author Fernando
 */
public class Alumno {

    private String lu;
    private String nombre;
    private String apellido;
    private double nota1;
    private double nota2;

    public Alumno(String lu, String nombre, String apellido) {
        this.lu = lu;
        this.nombre = nombre;
        this.apellido = apellido;
        this.nota1 = 0;
        this.nota2 = 0;
    }

    public void setNota1(double nota) {
        this.nota1 = nota;
    }

    public void setNota2(double nota) {
        this.nota2 = nota;
    }

    public double promedio() {
        double suma = this.nota1 + this.nota2;
        return suma / 2;
    }

    public boolean aprueba() {
        return promedio() >= 7;
    }

    public String leyendaAprueba() {
        return aprueba() ? "APROBADO" : "DESAPROBADO";
    }

    public void mostrar() {
        System.out.printf("Nombre y Apellido: %s %s %n", this.nombre, this.apellido);
        System.out.printf("LU: %s - Notas: %.2f - %.2f %n", this.lu, this.nota1, this.nota2);
        System.out.printf("Promedio: %.2f - %s %n", promedio(), leyendaAprueba());
    }

}
