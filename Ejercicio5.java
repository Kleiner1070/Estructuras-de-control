import java.util.Scanner;

/**
 * @author Kleiner Vitelio Toro Heras
 */
public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese una calificación entre 0 y 10: ");
        double calificacion = sc.nextDouble();

        if (calificacion < 0 || calificacion > 10) {
            System.out.println("Calificación fuera de rango. Debe estar entre 0 y 10.");
        } else if (calificacion >= 9.0) {
            System.out.println("Excelente");
        } else if (calificacion >= 8.0) {
            System.out.println("Muy Bueno");
        } else if (calificacion >= 7.0) {
            System.out.println("Bueno");
        } else if (calificacion >= 5.0) {
            System.out.println("Regular");
        } else {
            System.out.println("Deficiente");
        }

        sc.close();
    }
}
