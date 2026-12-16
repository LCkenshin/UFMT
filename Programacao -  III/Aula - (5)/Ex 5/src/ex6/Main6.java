package ex6;

import java.util.Scanner;

// Exercício 6
public class Main6 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        try {
            System.out.print("Descrição: ");
            String descricao = scan.nextLine().trim();
            System.out.print("Preço: ");
            double preco = Double.parseDouble(scan.nextLine().trim().replace(",", "."));
            System.out.print("Quantidade: ");
            int quantidade = Integer.parseInt(scan.nextLine().trim());

            if (preco < 0 || quantidade < 0) {
                throw new IllegalArgumentException("Preço e quantidade não podem ser negativos.");
            }
            System.out.printf("Valor total do estoque de %s: R$ %.2f%n", descricao, preco * quantidade);
        } catch (NumberFormatException e) {
            // precisa vir antes, pois é subclasse de IllegalArgumentException
            System.out.println("Preço ou quantidade em formato inválido.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        } finally {
            System.out.println("Cadastro encerrado.");
        }
    }
}
