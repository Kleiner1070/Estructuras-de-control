import java.util.Scanner;

/**
 * @author Kleiner Vitelio Toro Heras
 */
public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese su nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese su edad: ");
        int edad = sc.nextInt();
        sc.nextLine(); // Limpiar el salto de línea pendiente

        System.out.print("Ingrese su carrera: ");
        String carrera = sc.nextLine();

        System.out.print("Ingrese su estatura (en metros, ej. 1.72): ");
        double estatura = sc.nextDouble();

        System.out.println("\n--- Datos registrados ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Carrera: " + carrera);
        System.out.println("Estatura: " + estatura + " m");

        sc.close();
    }
}
