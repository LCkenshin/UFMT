package ex1;

import java.util.Scanner;

// Exercício 1
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        for (int i = 1; i <= 3; i++) {
            System.out.println("\nPar " + i);
            try {
                System.out.print("Primeiro número: ");
                int a = Integer.parseInt(scan.nextLine().trim());
                System.out.print("Segundo número: ");
                int b = Integer.parseInt(scan.nextLine().trim());

                System.out.println("Resultado da divisão inteira: " + (a / b));
            } catch (ArithmeticException e) {
                System.out.println("Não é possível dividir por zero.");
            } catch (NumberFormatException e) {
                System.out.println("Digite apenas números inteiros.");
            }
        }
    }
}
