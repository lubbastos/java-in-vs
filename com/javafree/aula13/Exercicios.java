package aula13;
import java.util.Scanner;
public class Exercicios {

    public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);            
            System.out.println("Digite outro número: ");
            String primeiroNumero =scan.nextLine();
            System.out.println("Digite mais um número: ");
            String segundoNumero =scan.nextLine();
            String somaDeles = primeiroNumero + segundoNumero;
            System.out.println("A soma dos dois números é: " + somaDeles);
            scan.close();

    }
}
