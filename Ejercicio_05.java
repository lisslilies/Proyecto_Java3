package tp2;

import java.util.Scanner;

public class Ejercicio_05 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Esta variable va a guardar la suma de todos los números pares.
        int sumaPares = 0;

        // Guardo el número que ingresa el usuario:
        int numero;

        // Uso while porque no sé de antemano cuántos números
        // va a ingresar el usuario. El ciclo termina cuando ingresa 0.
        while (true) {

            System.out.print("Ingrese un número (0 para terminar): ");
            numero = Integer.parseInt(scanner.nextLine());

            // Si el usuario ingresa 0, termino el ciclo.
            if (numero == 0) {
                break;
            }

            // Verifico si el número es par:
            // Si el resto de dividirlo por 2 es 0, significa que es par.
            if (numero % 2 == 0) {
                sumaPares = sumaPares + numero;
            }
        }

        // Muestro la suma de los números pares:
        System.out.println("La suma de los números pares es: " + sumaPares);

        scanner.close();
    }
}
