package ex3;

import java.util.HashMap;
import java.util.Scanner;

// Exercício 3
public class Main3 {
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
        HashMap<String, Integer> pessoas = new HashMap<>();

        while (pessoas.size() < 5) {
            System.out.print("Nome da pessoa " + (pessoas.size() + 1) + ": ");
            String nome = scan.nextLine().trim();
            if (nome.isEmpty() || pessoas.containsKey(nome)) {
                System.out.println("Nome vazio ou já cadastrado.");
                continue;
            }
            int idade = lerInteiro(scan, "Idade: ");
            if (idade < 0) {
                System.out.println("Idade inválida.");
                continue;
            }
            pessoas.put(nome, idade);
        }

        System.out.print("\nNome para consultar: ");
        String consulta = scan.nextLine().trim();
        if (pessoas.containsKey(consulta)) {
            System.out.println(consulta + " tem " + pessoas.get(consulta) + " anos.");
        } else {
            System.out.println(consulta + " não está cadastrado.");
        }

        System.out.print("Nome para remover: ");
        String remover = scan.nextLine().trim();
        if (pessoas.containsKey(remover)) {
            pessoas.remove(remover);
            System.out.println(remover + " foi removido.");
        } else {
            System.out.println(remover + " não está cadastrado.");
        }
        System.out.println("Mapa atualizado: " + pessoas);
    }
}
