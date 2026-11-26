package tp2;

import java.util.Scanner;

public class Ejercicio_03 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Pido la edad al usuario:
        System.out.print("Ingrese su edad: ");
        int edad = Integer.parseInt(scanner.nextLine());

        // Clasifico según el rango de edad:
        if (edad < 12) {
            System.out.println("Eres un Niño.");
        } else if (edad <= 17) {
            System.out.println("Eres un Adolescente.");
        } else if (edad <= 59) {
            System.out.println("Eres un Adulto.");
        } else {
            System.out.println("Eres un Adulto mayor.");
        }

        scanner.close();
    }
}
