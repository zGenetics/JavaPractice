package pkg23_09_25;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pedir primer número
        System.out.print("Ingresa el primer número: ");
        double num1 = sc.nextDouble();

        // Pedir segundo número
        System.out.print("Ingresa el segundo número: ");
        double num2 = sc.nextDouble();

        // Limpiar el buffer
        sc.nextLine();

        // Pedir operación
        System.out.print("Ingresa la operación (+, -, *, /): ");
        String operacion = sc.nextLine();

        double resultado;

        switch(operacion) {
            case "+":
                resultado = num1 + num2;
                System.out.println("suma: " + resultado);
                break;
            case "-":
                resultado = num1 - num2;
                System.out.println("resta: " + resultado);
                break;
            case "*":
                resultado = num1 * num2;
                System.out.println("multiplicacion: " + resultado);
                break;
            case "/":
                if (num2 != 0) {
                    resultado = num1 / num2;
                    System.out.println("division: " + resultado);
                } else {
                    System.out.println("Error: No se puede dividir entre cero.");
                }
                break;
            default:
                System.out.println("Operación no válida.");
                break;
        }

        sc.close();
    }
}
