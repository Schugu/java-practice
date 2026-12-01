package ejerciciosbucles;

import java.util.Scanner;

public class EjerciciosBucles {

    public static void main(String[] args) {
// Realizar un programa que muestre en pantalla los números del 1 al 35 (uno abajo del otro)
// Utiliza para esto alguna estructura repetitiva
//        for (int i = 1; i < 36; i++) {
//            System.out.println(i);
//        }


// Realizar un  programa que dado por teclado un límite numérico (por ejemplo 100) muestre en pantalla
// todos los números hasta ese límite (empezando por 1)
//           Scanner keyboard  = new Scanner(System.in); 
//           int limit;
//           
//           System.out.println("Ingrese un límite numérico: ");
//           limit = keyboard.nextInt();
//           
//           for (int i = 1; i <= limit; i++ ){
//               System.out.println(i);
//           }


// Realiza un programa que muestre por pantalla los números del 200 al 250 saltando de 2 en 2
// La secuencia debería ser 200...202...204...etc.
//               for(int i = 200; i <= 250; i++){
//                    if ((i % 2) == 0){
//                        System.out.println(i);
//                    }
//               }


// Realiza un programa que lleve a cabo la cuenta regresiva para el año nuevo. 
// La cuenta debe comenzar en 10 y terminar en 1
//                  for (int i = 10; i >= 1; i--){
//                     System.out.println(i);
//                  }


// Realize un programa que muestre por pantalla las palabras que sean ingresadas 
// hasta que ingrese la palabra "salir"
        Scanner keyboard = new Scanner(System.in);
        String palabra;

        do {
            System.out.println("Ingrese la palabra: ");
            palabra = keyboard.next();
            System.out.println(palabra);
        } while (!palabra.equalsIgnoreCase("Salir"));

    }
}
