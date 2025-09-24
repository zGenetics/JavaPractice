
package pkg13_08_2025;
import java.util.Scanner;
public class Main {

public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);

    System.out.print("Por favor, ingresa tu Nota1: ");
    double nota1 = scanner.nextDouble();
    System.out.print("Por favor, ingresa tu Nota2: ");
    double nota2 = scanner.nextDouble();
    System.out.print("Por favor, ingresa tu Nota3: ");
    double nota3 = scanner.nextDouble();        

    double promedio = (nota1 +nota2+nota3)/3;
    
    if(promedio>10){System.out.println("Aprobaste mascota");}
    else {System.out.println("jalaste nomas cojud");}
    

    scanner.close();

     

  }
    
}
