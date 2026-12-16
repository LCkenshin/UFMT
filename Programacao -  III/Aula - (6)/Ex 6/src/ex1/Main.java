package ex1;

import java.util.ArrayList;
import java.util.Scanner;

// Exercício 1
public class Main {
    static int lerInteiro(Scanner scan, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return Integer.parseInt(scan.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<Integer> numeros = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {
            numeros.add(lerInteiro(scan, "Número " + i + ": "));
        }

        System.out.println("Números cadastrados: " + numeros);

        int soma = 0;
        for (int numero : numeros) {
            soma += numero;
        }
        System.out.println("Soma: " + soma);
        System.out.printf("Média: %.2f%n", (double) soma / numeros.size());

        numeros.removeIf(numero -> numero % 2 == 0);
        System.out.println("Lista sem os pares: " + numeros);
    }
}
