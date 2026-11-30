import java.util.Scanner;

/**
 * @author Kleiner Vitelio Toro Heras
 */
public class Ejercicio11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el número #1: ");
        double numero = sc.nextDouble();

        double mayor = numero;
        double menor = numero;

        for (int i = 2; i <= 10; i++) {
            System.out.print("Ingrese el número #" + i + ": ");
            numero = sc.nextDouble();

            if (numero > mayor) {
                mayor = numero;
            } else if (numero < menor) {
                menor = numero;
            }
        }

        System.out.println("\n--- Resultados ---");
        System.out.println("Número mayor: " + mayor);
        System.out.println("Número menor: " + menor);

        sc.close();
    }
}
