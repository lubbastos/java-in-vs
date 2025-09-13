package exer11to13;
import java.util.Scanner;
public class exer2 {

     public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
                
            System.out.println("Digite um número: ");
            String seuNumero =scan.nextLine();
            System.out.println("O número informado foi: "+ seuNumero);

        scan.close();
    }
}