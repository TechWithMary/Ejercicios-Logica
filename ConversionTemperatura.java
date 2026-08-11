import java.util.Scanner;

public class ConversionTemperatura {

    public static void main(String[] args) {
        
       try (Scanner teclado = new Scanner(System.in)) {
        
        double celsius;
        double fahrenheit;

        System.out.println("== Bienvenido, aquí podrás convertir de Celsius a Fahrenheit ==\n");
        System.out.print("Ingrese la temperatura en grados Celsius: ");
        celsius = teclado.nextDouble();
        fahrenheit = (celsius * 9/5) + 32;
        System.out.println("\n== Resumen de la Conversión ==");
        System.out.println("Temperatura en Celsius: " + celsius);
        System.out.println("Temperatura en Fahrenheit: " + fahrenheit);
        teclado.close();

       }

    }
    
}
