package tp4.p4;

public class TP4P4 {

    public static void main(String[] args) {
        Alumno alum1 = new Alumno("2020", "Juan", "Perez");
        Alumno alum2 = new Alumno("2051", "María", "Gomez");

        alum1.setNota1(5.99);
        alum1.setNota2(10.0);

        alum2.setNota1(7.85);
        alum2.setNota2(8.5);

        alum1.mostrar();
        alum2.mostrar();
    }

}
