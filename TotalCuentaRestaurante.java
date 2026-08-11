import java.util.Scanner;

public class TotalCuentaRestaurante {

    public static void main(String[] args) {

        try (Scanner teclado = new Scanner(System.in)) {

            String nombreCliente;
            String platoPrincipal;
            String bebida;
            double precioPlatoPrincipal;
            double precioBebida;
            double subtotal;
            double IVA = 0.19;
            double totalPagar;

            System.out.println("== Bienvenido al Restaurante ==\n");
            System.out.print("Ingrese el nombre del cliente: ");
            nombreCliente = teclado.nextLine();
            System.out.print("Ingrese el nombre del plato principal: ");
            platoPrincipal = teclado.nextLine();
            System.out.print("Ingrese el precio del plato principal: ");
            precioPlatoPrincipal = teclado.nextDouble();
            teclado.nextLine(); 
            System.out.print("Ingrese el nombre de la bebida: ");
            bebida = teclado.nextLine();
            System.out.print("Ingrese el precio de la bebida: ");
            precioBebida = teclado.nextDouble();

            subtotal = precioPlatoPrincipal + precioBebida;
            totalPagar = subtotal + (subtotal * IVA);

            System.out.println("\n== Resumen de la Cuenta ==");
            System.out.println("Cliente: " + nombreCliente);
            System.out.println("Plato Principal: " + platoPrincipal + " - Precio: $" + precioPlatoPrincipal);
            System.out.println("Bebida: " + bebida + " - Precio: $" + precioBebida);
            System.out.println("Subtotal: $" + subtotal);
            System.out.println("IVA (19%): $" + (subtotal * IVA));
            System.out.println("Total a Pagar: $" + totalPagar);        
            teclado.close();
        }


    }
    
}
