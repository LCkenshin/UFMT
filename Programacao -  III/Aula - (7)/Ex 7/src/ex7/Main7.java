package ex7;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Exercício 7
public class Main7 {
    static final File ARQUIVO = new File("alunos.txt");

    static void cadastrar(Scanner scan) {
        System.out.print("Nome: ");
        String nome = scan.nextLine().trim();
        System.out.print("Curso: ");
        String curso = scan.nextLine().trim();
        System.out.print("Nota: ");
        String texto = scan.nextLine().trim().replace(",", ".");

        // O ";" separa os campos no arquivo, por isso não pode ser digitado
        if (nome.isEmpty() || curso.isEmpty() || nome.contains(";") || curso.contains(";")) {
            System.out.println("Nome ou curso inválido.");
            return;
        }
        double nota;
        try {
            nota = Double.parseDouble(texto);
        } catch (NumberFormatException e) {
            System.out.println("Nota inválida.");
            return;
        }
        if (!(nota >= 0 && nota <= 10)) {
            System.out.println("A nota deve estar entre 0 e 10.");
            return;
        }

        // true = acrescenta ao final, sem apagar os registros anteriores
        try (PrintStream saida = new PrintStream(new FileOutputStream(ARQUIVO, true), false, "UTF-8")) {
            saida.println(nome + ";" + curso + ";" + nota);
            System.out.println(saida.checkError() ? "Erro ao gravar." : "Aluno cadastrado.");
        } catch (IOException e) {
            System.out.println("Erro ao gravar: " + e.getMessage());
        }
    }

    static List<String[]> lerRegistros() {
        List<String[]> registros = new ArrayList<>();
        if (!ARQUIVO.exists()) {
            System.out.println("O arquivo alunos.txt não existe.");
            return registros;
        }
        try (BufferedReader buffer = new BufferedReader(
                new InputStreamReader(new FileInputStream(ARQUIVO), StandardCharsets.UTF_8))) {
            String linha;
            while ((linha = buffer.readLine()) != null) {
                String[] campos = linha.split(";");
                if (campos.length == 3) {
                    registros.add(campos);
                }
            }
            if (registros.isEmpty()) {
                System.out.println("O arquivo está vazio.");
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler: " + e.getMessage());
        }
        return registros;
    }

    static void listar() {
        for (String[] r : lerRegistros()) {
            System.out.println("Nome: " + r[0] + " | Curso: " + r[1] + " | Nota: " + r[2]);
        }
    }

    static void exibirMedia() {
        List<String[]> registros = lerRegistros();
        if (registros.isEmpty()) {
            return;
        }
        double soma = 0;
        try {
            for (String[] r : registros) {
                soma += Double.parseDouble(r[2]);
            }
            System.out.printf("Média das notas: %.2f%n", soma / registros.size());
        } catch (NumberFormatException e) {
            System.out.println("Há uma nota inválida no arquivo.");
        }
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String opcao;

        do {
            System.out.println("\n1-Cadastrar  2-Listar  3-Média  0-Sair");
            System.out.print("Opção: ");
            opcao = scan.nextLine().trim();

            switch (opcao) {
                case "1":
                    cadastrar(scan);
                    break;
                case "2":
                    listar();
                    break;
                case "3":
                    exibirMedia();
                    break;
                case "0":
                    System.out.println("Programa encerrado.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (!opcao.equals("0"));
    }
}
