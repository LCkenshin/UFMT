package ex7;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

// Exercício 7
public class Main7 {
    static double media(List<Double> notas) {
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        return soma / notas.size();
    }

    static void listar(Map<String, List<Double>> alunos) {
        System.out.println("\nAlunos cadastrados: " + alunos.size());
        for (Map.Entry<String, List<Double>> aluno : alunos.entrySet()) {
            System.out.printf("%s - média %.2f%n", aluno.getKey(), media(aluno.getValue()));
        }
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Map<String, List<Double>> alunos = new HashMap<>();

        // Cadastro
        while (true) {
            System.out.print("Nome do aluno (ou \"fim\"): ");
            String nome = scan.nextLine().trim();
            if (nome.equalsIgnoreCase("fim")) {
                break;
            }
            if (nome.isEmpty()) {
                continue;
            }
            // Se o aluno já existe, as novas notas vão para a mesma lista
            List<Double> notas = alunos.getOrDefault(nome, new ArrayList<>());
            while (true) {
                System.out.print("Nota (ou \"fim\"): ");
                String texto = scan.nextLine().trim();
                if (texto.equalsIgnoreCase("fim")) {
                    break;
                }
                try {
                    double nota = Double.parseDouble(texto.replace(",", "."));
                    if (nota >= 0 && nota <= 10) {
                        notas.add(nota);
                    } else {
                        System.out.println("A nota deve estar entre 0 e 10.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Nota inválida.");
                }
            }
            if (notas.isEmpty()) {
                System.out.println("Aluno sem notas, não cadastrado.");
            } else {
                alunos.put(nome, notas);
            }
        }

        listar(alunos);

        System.out.print("\nConsultar aluno: ");
        String consulta = scan.nextLine().trim();
        if (alunos.containsKey(consulta)) {
            System.out.printf("Notas: %s | Média: %.2f%n", alunos.get(consulta), media(alunos.get(consulta)));
        } else {
            System.out.println("Aluno não encontrado.");
        }

        System.out.print("Remover aluno: ");
        String remover = scan.nextLine().trim();
        System.out.println(alunos.remove(remover) != null ? "Aluno removido." : "Aluno não encontrado.");

        listar(alunos);
    }
}
