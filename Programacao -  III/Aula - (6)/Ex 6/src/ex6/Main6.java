package ex6;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// Exercício 6
public class Main6 {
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

    static int lerQuantidade(Scanner scan) {
        int quantidade = lerInteiro(scan, "Quantidade: ");
        while (quantidade < 0) {
            System.out.println("A quantidade não pode ser negativa.");
            quantidade = lerInteiro(scan, "Quantidade: ");
        }
        return quantidade;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        HashMap<String, Integer> estoque = new HashMap<>();
        int opcao;

        do {
            System.out.println("\n1-Cadastrar  2-Consultar  3-Atualizar  4-Remover  5-Exibir  0-Sair");
            opcao = lerInteiro(scan, "Opção: ");

            if (opcao >= 1 && opcao <= 4) {
                System.out.print("Produto: ");
                String produto = scan.nextLine().trim();

                if (opcao == 1) {
                    if (produto.isEmpty() || estoque.containsKey(produto)) {
                        System.out.println("Nome vazio ou produto já cadastrado.");
                    } else {
                        estoque.put(produto, lerQuantidade(scan));
                        System.out.println("Produto cadastrado.");
                    }
                } else if (!estoque.containsKey(produto)) {
                    System.out.println("Produto não encontrado.");
                } else if (opcao == 2) {
                    System.out.println("Quantidade: " + estoque.get(produto));
                } else if (opcao == 3) {
                    estoque.put(produto, lerQuantidade(scan));
                    System.out.println("Quantidade atualizada.");
                } else {
                    estoque.remove(produto);
                    System.out.println("Produto removido.");
                }
            } else if (opcao == 5) {
                if (estoque.isEmpty()) {
                    System.out.println("Estoque vazio.");
                }
                for (Map.Entry<String, Integer> item : estoque.entrySet()) {
                    System.out.println(item.getKey() + ": " + item.getValue());
                }
            } else if (opcao != 0) {
                System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }
}
