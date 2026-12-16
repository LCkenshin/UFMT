package ex2;

import java.util.HashSet;
import java.util.Scanner;

// Exercício 2
public class Main2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        HashSet<String> palavras = new HashSet<>();

        while (true) {
            System.out.print("Palavra (ou \"fim\"): ");
            String palavra = scan.nextLine().trim();
            if (palavra.equalsIgnoreCase("fim")) {
                break;
            }
            if (!palavra.isEmpty()) {
                palavras.add(palavra);
            }
        }

        System.out.println("\nPalavras únicas:");
        for (String palavra : palavras) {
            System.out.println(palavra);
        }
        System.out.println("A palavra \"Java\" foi digitada? " + (palavras.contains("Java") ? "Sim" : "Não"));
        System.out.println("Quantidade de palavras distintas: " + palavras.size());
    }
}
