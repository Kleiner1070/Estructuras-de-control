import java.util.Scanner;

/**
 * @author Kleiner Vitelio Toro Heras
 */
public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int suma = 0;
        int cantidad = 10;

        for (int i = 1; i <= cantidad; i++) {
            System.out.print("Ingrese el número entero #" + i + ": ");
            int numero = sc.nextInt();
            suma += numero;
        }

        double promedio = (double) suma / cantidad;

        System.out.println("\n--- Resultados ---");
        System.out.println("Suma: " + suma);
        System.out.println("Promedio: " + promedio);

        sc.close();
    }
}
