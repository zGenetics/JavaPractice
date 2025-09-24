
package pkg19_08_2025;
import java.util.Scanner;
public class Main {
    
    @SuppressWarnings("empty-statement")
    public static void main(String[] args) {
    /*    
        double n1 = 15;
        double n2 = 15;
        double n3 = 10;
        double resultado = (n1+n2+n3)/3;
        String nombre = "Carlos"; */
        /*if(resultado>10){
            System.out.println("aprobado");}
        else {
            System.out.println("desaprobado");}*/
        /*for(int i= 10;i>=0;i--){
            int x = i * 7 + 2;
            System.out.println("la multiplicacion de " + 7 +" x " +i + " + "+ 2+" es :" + x);*/
       /* int i = 5;
        int a = 0;
        
        while( i<=10){
            a = i + 20;
            if (a==26){System.out.println("aprobaste");}          
            i++;
        } */
      /* int i = 1; 
       do {System.out.println(i);
       i++;}
       while (i<=5);} */
      /* Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa un número: ");
        int numero = scanner.nextInt();

        System.out.print("¿Cuántas veces quieres repetirlo? ");
        int veces = scanner.nextInt();

        for (int i = 1; i <= veces; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(numero);
            }
            System.out.println(); // salto de línea después de cada fila
        }

        scanner.close(); */
         Scanner scanner = new Scanner(System.in);
        
        // Solicitar el nombre del estudiante
        System.out.print("Ingresa tu nombre: ");
        String nombre = scanner.nextLine();
        
        // Solicitar la cantidad de notas
        System.out.print("Ingresa la cantidad de notas: ");
        int cantidadNotas = scanner.nextInt();
        
        // Validar que la cantidad de notas sea positiva
        while (cantidadNotas <= 0) {
            System.out.print("Por favor, ingresa un número válido de notas (mayor a 0): ");
            cantidadNotas = scanner.nextInt();
        }
        
        // Arreglo para almacenar las notas
        double[] notas = new double[cantidadNotas];
        double suma = 0;
        
        // Ingresar las notas y mostrar estado por cada una
        for (int i = 0; i < cantidadNotas; i++) {
            System.out.print("Ingresa la nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
            suma += notas[i];
            // Mostrar si la nota individual está aprobada o jalada
            System.out.println("Nota " + (i + 1) + ": " + notas[i] + " - " + 
                (notas[i] > 10 ? "Aprobado" : "Jalado"));
        }
       
        
        scanner.close();
    }
}
