import java.util.Scanner;

public class Circulo {

    public static double calcularArea(double radio) {
        return Math.PI * Math.pow(radio, 2);
    }

    public static double calcularPerimetro(double radio) {
        return 2 * Math.PI * radio;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa el radio del círculo: ");
        double radio = scanner.nextDouble();

        if (radio < 0) {
            System.out.println("El radio no puede ser un número negativo.");
        } else {
            double area = calcularArea(radio);
            double perimetro = calcularPerimetro(radio);

            System.out.printf("Área del círculo: %.4f%n", area);
            System.out.printf("Perímetro del círculo: %.4f%n", perimetro);
        }

        scanner.close();
    }
}