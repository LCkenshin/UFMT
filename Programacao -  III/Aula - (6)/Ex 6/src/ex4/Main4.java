package ex4;

import java.util.ArrayList;
import java.util.Scanner;

// Exercício 4
public class Main4 {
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
        ArrayList<String> livros = new ArrayList<>();
        int opcao;

        do {
            System.out.println("\n1-Adicionar  2-Listar  3-Pesquisar  4-Remover  0-Sair");
            opcao = lerInteiro(scan, "Opção: ");

            switch (opcao) {
                case 1:
                    System.out.print("Título: ");
                    String titulo = scan.nextLine().trim();
                    if (titulo.isEmpty()) {
                        System.out.println("O título não pode ser vazio.");
                    } else {
                        livros.add(titulo);
                        System.out.println("Livro adicionado.");
                    }
                    break;
                case 2:
                    for (int i = 0; i < livros.size(); i++) {
                        System.out.println(i + " - " + livros.get(i));
                    }
                    System.out.println("Total de livros: " + livros.size());
                    break;
                case 3:
                    System.out.print("Título procurado: ");
                    String busca = scan.nextLine().trim();
                    int posicao = -1;
                    for (int i = 0; i < livros.size(); i++) {
                        if (livros.get(i).equalsIgnoreCase(busca)) {
                            posicao = i;
                            break;
                        }
                    }
                    System.out.println(posicao >= 0 ? "Encontrado no índice " + posicao : "Livro não encontrado.");
                    break;
                case 4:
                    int indice = lerInteiro(scan, "Índice: ");
                    if (indice >= 0 && indice < livros.size()) {
                        System.out.println("Removido: " + livros.remove(indice));
                    } else {
                        System.out.println("Índice inválido.");
                    }
                    break;
                case 0:
                    System.out.println("Programa encerrado.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }
}
