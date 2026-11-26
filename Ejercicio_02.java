package tp2;

import java.util.Scanner;

public class Ejercicio_02 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Solicito los tres números:
        System.out.print("Ingrese el primer número: ");
        int num1 = Integer.parseInt(scanner.nextLine());

        System.out.print("Ingrese el segundo número: ");
        int num2 = Integer.parseInt(scanner.nextLine());

        System.out.print("Ingrese el tercer número: ");
        int num3 = Integer.parseInt(scanner.nextLine());

        // Supongo que el primero es el mayor
        int mayor = num1;

        // Comparo con el segundo número
        if (num2 > mayor) {
            mayor = num2;
        }

        // Comparo con el tercer número
        if (num3 > mayor) {
            mayor = num3;
        }

        // Muestro el resultado
        System.out.println("El mayor es: " + mayor);

        scanner.close();
    }
}