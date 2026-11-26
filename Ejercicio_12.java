package tp2;

public class Ejercicio_12 {

    public static void main(String[] args) {

        // Creo un array con los precios iniciales de los productos:
        double[] precios = {199.99, 299.50, 149.75, 399.00, 89.99};

        System.out.println("Precios originales:");

        // Recorro el array para mostrar todos los precios:
        for (double precio : precios) {
            System.out.println("Precio: $" + precio);
        }

        // Modifico el tercer precio.
        // Los índices de los arrays empiezan en 0,
        // por eso el tercer elemento está en la posición 2.
        precios[2] = 129.99;

        System.out.println("\nPrecios modificados:");

        // Vuelvo a recorrer el array para mostrar los nuevos valores:
        for (double precio : precios) {
            System.out.println("Precio: $" + precio);
        }
    }
}