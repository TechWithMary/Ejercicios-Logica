import java.text.DecimalFormat;
import java.util.Scanner;

public class AreaRectangulo {

    public static void main(String[] args) {

       try (Scanner teclado = new Scanner(System.in)) {

        double base;
        double altura;
        double area;

        System.out.println("Bienvenido, aquí podrás calcular el área de un rectángulo\n");
        System.out.print("Ingrese la base del rectángulo: ");
        base = teclado.nextDouble();
        System.out.print("Ingrese la altura del rectángulo: ");
        altura = teclado.nextDouble();
        area = base * altura;
        DecimalFormat formato = new DecimalFormat("#.##"); // Creamos un objeto de la clase DecimalFormat llamado formato, que nos permitirá formatear el número a dos decimales
        System.out.println("\n== Resumen del Área ==");
        System.out.println("Base: " + base);
        System.out.println("Altura: " + altura);
        System.out.println("Área: " + formato.format(area)); // Mostramos el área del rectángulo formateada a dos decimales utilizando el objeto formato
        teclado.close();

    }
    
  }

}
