package tp2;

import java.util.Scanner;

public class Ejercicio_06 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Estas variables son contadores.
        // Empiezan en 0 porque todavía no ingresamos ningún número.
        int positivos = 0;
        int negativos = 0;
        int ceros = 0;

        // Uso for porque sé exactamente que tengo que pedir 10 números.
        for (int i = 1; i <= 10; i++) {

            System.out.print("Ingrese el número " + i + ": ");
            int numero = Integer.parseInt(scanner.nextLine());

            // Si el número es mayor que 0, es positivo.
            if (numero > 0) {
                positivos++;

            // Si es menor que 0, es negativo.
            } else if (numero < 0) {
                negativos++;

            // Si no es positivo ni negativo, entonces es 0.
            } else {
                ceros++;
            }
        }

        // Muestro los resultados de los contadores:
        System.out.println("\nResultados:");
        System.out.println("Positivos: " + positivos);
        System.out.println("Negativos: " + negativos);
        System.out.println("Ceros: " + ceros);

        scanner.close();
    }
}
