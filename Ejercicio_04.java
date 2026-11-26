package tp2;

import java.util.Scanner;

public class Ejercicio_04 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Solicito el precio:
        System.out.print("Ingrese el precio del producto: ");
        double precio = Double.parseDouble(scanner.nextLine());

        // Solicito la categoría:
        System.out.print("Ingrese la categoría (A, B o C): ");
        String categoria = scanner.nextLine().toUpperCase();

        double descuento = 0;

        // Uso switch porque hay varias opciones posibles:
        switch (categoria) {

            case "A":
                descuento = 0.10;
                break;

            case "B":
                descuento = 0.15;
                break;

            case "C":
                descuento = 0.20;
                break;

            default:
                System.out.println("Categoría inválida.");
                return;
        }

        double montoDescuento = precio * descuento;
        double precioFinal = precio - montoDescuento;

        System.out.println("Descuento aplicado: " + (descuento * 100) + "%");
        System.out.println("Precio final: $" + precioFinal);

        scanner.close();
    }
}
