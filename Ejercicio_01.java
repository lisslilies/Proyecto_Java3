package tp2;

import java.util.Scanner;

public class Ejercicio_01 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Pido el año al usuario porque necesito ese dato 
        // para poder comprobar si es bisiesto.
        System.out.print("Ingrese un año: ");

        // Uso nextLine() y después Integer.parseInt()
        // para leer el dato como texto y convertirlo a entero.
        // Asi evito problemas con el buffer de Scanner.
        int anio = Integer.parseInt(scanner.nextLine());

        // Compruebo las condiciones que debe cumplir un año bisiesto.
        // Tiene que ser divisible por 4 y no por 100,
        // excepto cuando también es divisible por 400.
        boolean esBisiesto = (anio % 4 == 0 && anio % 100 != 0)
                || (anio % 400 == 0);

        // Si la condición es verdadera, muestro que es bisiesto.
        if (esBisiesto) {
            System.out.println("El año " + anio + " es bisiesto.");
        } else {
            // Si no cumple las condiciones, no es bisiesto.
            System.out.println("El año " + anio + " no es bisiesto.");
        }

        scanner.close();
    }
}