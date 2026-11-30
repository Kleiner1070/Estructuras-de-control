import java.util.Scanner;

/**
 * @author Kleiner Vitelio Toro Heras
 */
public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int contador = 0;
        double sumaTotal = 0;

        while (true) {
            System.out.print("Ingrese un número positivo (un número negativo para terminar): ");
            double numero = sc.nextDouble();

            if (numero < 0) {
                break;
            }

            contador++;
            sumaTotal += numero;
        }

        System.out.println("\n--- Resultados ---");
        System.out.println("Cantidad de números ingresados: " + contador);
        System.out.println("Suma total: " + sumaTotal);

        sc.close();
    }
}
