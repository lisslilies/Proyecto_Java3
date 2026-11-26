package tp2;

import java.util.Scanner;

public class Ejercicio_07 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int nota;

        // Uso do-while porque necesito pedir la nota
        // por lo menos una vez antes de comprobar si es válida.
        do {

            System.out.print("Ingrese una nota (0-10): ");
            nota = Integer.parseInt(scanner.nextLine());

            // Si la nota está fuera del rango, muestro un mensaje de error.
            if (nota < 0 || nota > 10) {
                System.out.println("Error: Nota inválida. Ingrese una nota entre 0 y 10.");
            }

        // El ciclo se repite mientras la nota no sea válida.
        } while (nota < 0 || nota > 10);

        System.out.println("Nota guardada correctamente.");

        scanner.close();
    }
}
