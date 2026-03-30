// Nome: Jonathan Espindola
// Matricula: 1252211620392

import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner (System.in);

        int numero = -1;
        int soma = 0;

        while (numero != 0) {
            System.out.print("Digite um número (0 para encerrar): ");
            numero = scanner.nextInt();

            if (numero != 0) {
                soma += numero; // acumula na soma
            }
        }

        System.out.println("Soma total: " + soma);
                
        scanner.close();



    }
}