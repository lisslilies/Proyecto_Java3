package tp2;

public class Ejercicio_13 {

    // Muestra los elementos del array usando recursividad:
    public static void mostrarPrecios(double[] precios, int indice) {

        // Esta es la condición de corte.
        // Cuando el índice llega al tamaño del array,
        // significa que ya mostramos todos los elementos.
        if (indice == precios.length) {
            return;
        }

        // Muestro el precio que corresponde al índice actual:
        System.out.println("Precio: $" + precios[indice]);

        // Llamo nuevamente a la función pasando el siguiente índice:
        mostrarPrecios(precios, indice + 1);
    }

    public static void main(String[] args) {

        // Creo el array con los precios iniciales:
        double[] precios = {199.99, 299.50, 149.75, 399.00, 89.99};

        System.out.println("Precios originales:");

        // Empiezo la recursividad desde el índice 0:
        mostrarPrecios(precios, 0);

        // Modifico el tercer precio del array:
        precios[2] = 129.99;

        System.out.println("\nPrecios modificados:");

        // Vuelvo a llamar a la función recursiva
        // para mostrar el array después de la modificación:
        mostrarPrecios(precios, 0);
    }
}