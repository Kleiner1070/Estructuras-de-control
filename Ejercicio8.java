import java.util.Scanner;

/**
 * @author Kleiner Vitelio Toro Heras
 */
public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String contrasenaCorrecta = "java2026";
        String contrasenaIngresada;

        do {
            System.out.print("Ingrese la contraseña: ");
            contrasenaIngresada = sc.nextLine();

            if (!contrasenaIngresada.equals(contrasenaCorrecta)) {
                System.out.println("Contraseña incorrecta. Intente nuevamente.");
            }
        } while (!contrasenaIngresada.equals(contrasenaCorrecta));

        System.out.println("Acceso concedido.");

        sc.close();
    }
}
