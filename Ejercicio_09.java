package tp2;

import java.util.Scanner;

public class Ejercicio_09 {

    // Esto calcula solamente el costo del envío:
    public static double calcularCostoEnvio(double peso, String zona) {

        double costoPorKg;

        // Compruebo la zona para saber cuánto cuesta cada kilo:
        if (zona.equalsIgnoreCase("Nacional")) {
            costoPorKg = 5;
        } else if (zona.equalsIgnoreCase("Internacional")) {
            costoPorKg = 10;
        } else {
            // Si la zona no coincide con ninguna de las opciones,
            // devuelvo 0 para indicar que no se pudo calcular:
            return 0;
        }

        // Multiplico el peso por el precio de cada kilo:
        return peso * costoPorKg;
    }

    // Esto suma el precio del producto y el costo del envío:
    public static double calcularTotalCompra(double precioProducto,
                                             double costoEnvio) {

        return precioProducto + costoEnvio;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el precio del producto: ");
        double precioProducto = Double.parseDouble(scanner.nextLine());

        System.out.print("Ingrese el peso del paquete en kg: ");
        double peso = Double.parseDouble(scanner.nextLine());

        System.out.print("Ingrese la zona de envío (Nacional/Internacional): ");
        String zona = scanner.nextLine();

        // Primero calculo el costo del envío:
        double costoEnvio = calcularCostoEnvio(peso, zona);

        // Después uso ese resultado para calcular el total:
        double total = calcularTotalCompra(precioProducto, costoEnvio);

        System.out.println("El costo de envío es: " + costoEnvio);
        System.out.println("El total a pagar es: " + total);

        scanner.close();
    }
}
