package tp2;

import java.util.Scanner;

public class Ejercicio_11 {

    // Esta es una variable global porque está declarada fuera de los métodos.
    // Representa un descuento fijo del 10%.
    static double DESCUENTO_ESPECIAL = 0.10;

    public static void calcularDescuentoEspecial(double precio) {

        // Calculo cuánto dinero representa el descuento:
        double descuentoAplicado = precio * DESCUENTO_ESPECIAL;

        // Calculo el precio que queda después de aplicar el descuento:
        double precioFinal = precio - descuentoAplicado;

        System.out.println("El descuento especial aplicado es: " + descuentoAplicado);
        System.out.println("El precio final con descuento es: " + precioFinal);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el precio del producto: ");
        double precio = Double.parseDouble(scanner.nextLine());

        // Llamo al método para calcular y mostrar el descuento:
        calcularDescuentoEspecial(precio);

        scanner.close();
    }
}