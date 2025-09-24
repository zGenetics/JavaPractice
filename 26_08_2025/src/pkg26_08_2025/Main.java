package pkg26_08_2025;import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int cantidadNotas = 0;

        // Pedir la cantidad de notas
        while (true) {
            System.out.print("¿Cuántas notas desea ingresar? ");
            if (scanner.hasNextInt()) {
                cantidadNotas = scanner.nextInt();
                if (cantidadNotas > 0) {
                    break; // valor válido
                } else {
                    System.out.println("Por favor, ingrese un número mayor a 0.");
                }
            } else {
                System.out.println("Entrada inválida. Debe ser un número entero.");
                scanner.next(); // limpiar entrada incorrecta
            }
        }

        double[] notas = new double[cantidadNotas];
        double suma = 0;

        // Pedir las notas una por una
        for (int i = 0; i < cantidadNotas; i++) {
            while (true) {
                System.out.print("Ingrese la nota " + (i + 1) + ": ");
                if (scanner.hasNextDouble()) {
                    double nota = scanner.nextDouble();
                    if (nota >= 0 && nota <= 20) { // ahora de 0 a 20
                        notas[i] = nota;
                        suma += nota;
                        break;
                    } else {
                        System.out.println("La nota debe estar entre 0 y 20.");
                    }
                } else {
                    System.out.println("Entrada inválida. Debe ser un número.");
                    scanner.next(); // limpiar entrada incorrecta
                }
            }
        }

        // Calcular promedio
        double promedio = suma / cantidadNotas;

        // Mostrar resultado
        System.out.println("\n--- Resultados ---");
        System.out.println("Promedio de las notas: " + promedio);
    }
}