import java.util.Scanner;

public class VerificarEdad {

    public static boolean puedeVotar(int edad) {
        return edad >= 18;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa tu edad: ");
        int edad = scanner.nextInt();

        if (edad < 0) {
            System.out.println("La edad ingresada no es válida.");
        } else {
            boolean elegible = puedeVotar(edad);
            System.out.println("¿Puede votar?: " + elegible);

            if (elegible) {
                System.out.println("La persona es elegible para votar.");
            } else {
                System.out.println("La persona aún no es elegible para votar.");
            }
        }

        scanner.close();
    }
}