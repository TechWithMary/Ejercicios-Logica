import java.util.Scanner; // Importamos la clase Scanner para poder leer datos desde la consola, lo que se escribe en el teclado

public class Tienda { // Definimos la clase Tienda(oPrincipal) que contendrá el método main, que es el punto de entrada del programa

    public static void main(String[] args) { // Definimos el método main, que es el punto de entrada del programa. Este método es donde se ejecutará el código principal de la aplicación

        try (Scanner teclado = new Scanner(System.in)) { // Creamos un objeto de la clase Scanner llamado teclado, que nos permitirá leer datos desde la consola

        String nombreProducto; // Declaramos una variable de tipo String llamada nombreProducto, que almacenará el nombre del producto ingresado por el usuario
        double precio; // Declaramos una variable de tipo double llamada precio, que almacenará el precio del producto ingresado por el usuario
        int cantidad; // Declaramos una variable de tipo int llamada cantidad, que almacenará la cantidad de productos ingresada por el usuario
        double totalCompra; // Declaramos una variable de tipo double llamada totalCompra, que almacenará el total de la compra

        System.out.println("== Bienvenido a la Tienda ==\n"); // Mostramos un mensaje de bienvenida al usuario
        System.out.print("Ingrese el nombre del producto: "); // Mostramos un mensaje solicitando al usuario que ingrese el nombre del producto
        nombreProducto = teclado.nextLine(); // Leemos la línea completa ingresada por el usuario y la almacenamos en la variable nombreProducto

        System.out.print("Ingrese el precio del producto: "); // Mostramos un mensaje solicitando al usuario que ingrese el precio del producto
        precio = teclado.nextDouble(); // Leemos el valor ingresado por el usuario y lo almacenamos en la variable precio

        System.out.print("Ingrese la cantidad de productos: "); // Mostramos un mensaje solicitando al usuario que ingrese la cantidad de productos
        cantidad = teclado.nextInt(); // Leemos el valor ingresado por el usuario y lo almacenamos en la variable cantidad

        totalCompra = precio * cantidad; // Calculamos el total de la compra multiplicando el precio por la cantidad y lo almacenamos en la variable totalCompra

        System.out.println("\n== Resumen de la Compra =="); // Mostramos un mensaje indicando que se mostrará el resumen de la compra
        System.out.println("Producto: " + nombreProducto); // Mostramos el nombre del producto ingresado por el usuario
        System.out.println("Precio: $" + precio); // Mostramos el precio del producto ingresado por el usuario
        System.out.println("Cantidad: " + cantidad); // Mostramos la cantidad de productos ingresada por el usuario
        System.out.println("Total: $" + totalCompra); // Mostramos el total de la compra calculado anteriormente

        teclado.close(); // Cerramos el objeto Scanner para liberar los recursos asociados a él

        //NumberFormat formatoCOP = NumberFormat.getCurrencyInstance(colombia); es para peso colombiano.

    }
  }
}