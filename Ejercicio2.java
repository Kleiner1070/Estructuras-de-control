import java.util.Scanner;

/**
 * @author Kleiner Vitelio Toro Heras
 */
public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el primer número entero: ");
        int num1 = sc.nextInt();

        System.out.print("Ingrese el segundo número entero: ");
        int num2 = sc.nextInt();

        int suma = num1 + num2;
        int resta = num1 - num2;
        int multiplicacion = num1 * num2;

        System.out.println("\n--- Resultados ---");
        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicación: " + multiplicacion);

        if (num2 != 0) {
            int division = num1 / num2;
            int residuo = num1 % num2;
            System.out.println("División entera: " + division);
            System.out.println("Residuo: " + residuo);
        } else {
            System.out.println("División: No es posible dividir entre cero.");
            System.out.println("Residuo: No es posible calcular el residuo entre cero.");
        }

        sc.close();
    }
}
