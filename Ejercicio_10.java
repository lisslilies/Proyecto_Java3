package tp2;

import java.util.Scanner;

public class Ejercicio_10 {

    // Creo esto para hacer el cálculo del nuevo stock:
    public static int actualizarStock(int stockActual,
                                      int cantidadVendida,
                                      int cantidadRecibida) {

        // Primero resto los productos que se vendieron
        // y después sumo los productos que se recibieron:
        int nuevoStock = stockActual - cantidadVendida + cantidadRecibida;

        return nuevoStock;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el stock actual del producto: ");
        int stockActual = Integer.parseInt(scanner.nextLine());

        System.out.print("Ingrese la cantidad vendida: ");
        int cantidadVendida = Integer.parseInt(scanner.nextLine());

        System.out.print("Ingrese la cantidad recibida: ");
        int cantidadRecibida = Integer.parseInt(scanner.nextLine());

        // Llamo al método pasando los tres datos ingresados:
        int nuevoStock = actualizarStock(
                stockActual,
                cantidadVendida,
                cantidadRecibida
        );

        System.out.println("El nuevo stock del producto es: " + nuevoStock);

        scanner.close();
    }
}