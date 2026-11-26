package tp2;

import java.util.Scanner;

public class Ejercicio_08 {

    // Creo este método para separar el cálculo del resto del programa:
    public static double calcularPrecioFinal(double precioBase,
                                              double impuesto,
                                              double descuento) {

        // Paso los porcentajes a decimal:
        impuesto = impuesto / 100;
        descuento = descuento / 100;

        // Aplico la fórmula del ejercicio:
        double precioFinal = precioBase
                + (precioBase * impuesto)
                - (precioBase * descuento);

        // Devuelvo el resultado para poder mostrarlo desde main:
        return precioFinal;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el precio base del producto: ");
        double precioBase = Double.parseDouble(scanner.nextLine());

        System.out.print("Ingrese el impuesto en porcentaje (Ejemplo: 10 para 10%): ");
        double impuesto = Double.parseDouble(scanner.nextLine());

        System.out.print("Ingrese el descuento en porcentaje (Ejemplo: 5 para 5%): ");
        double descuento = Double.parseDouble(scanner.nextLine());

        // Llamo al método para realizar el cálculo:
        double precioFinal = calcularPrecioFinal(
                precioBase, impuesto, descuento
        );

        System.out.println("El precio final del producto es: " + precioFinal);

        scanner.close();
    }
}