package ex2;

import java.util.Scanner;

// Exercício 2
public class Main2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        String texto = scan.nextLine();

        try {
            int numero = Integer.parseInt(texto.trim());
            System.out.println("Número convertido: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("\"" + texto + "\" não é um inteiro válido.");
        } finally {
            System.out.println("Encerrando programa...");
        }
    }
}
