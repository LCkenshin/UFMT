package ex6;

import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Scanner;

// Exercício 6
public class Main6 {
    static void listar(File diretorio, boolean detalhes) {
        File[] itens = diretorio.listFiles();
        if (itens == null) {
            System.out.println("Operação não concluída: diretório inválido.");
            return;
        }
        if (itens.length == 0) {
            System.out.println("Diretório vazio.");
        }
        for (File item : itens) {
            String tipo = item.isDirectory() ? "[DIR] " : "[ARQ] ";
            if (!detalhes) {
                System.out.println(tipo + item.getName());
            } else if (item.isFile()) {
                System.out.println(item.getAbsolutePath() + " - " + item.length() + " bytes");
            }
        }
    }

    static void criarArquivo(File diretorio, Scanner scan) {
        if (!diretorio.isDirectory()) {
            System.out.println("Operação não concluída: diretório inválido.");
            return;
        }
        System.out.print("Nome do arquivo (sem .txt): ");
        String nome = scan.nextLine().trim();
        if (nome.isEmpty() || nome.contains("/") || nome.contains("\\")) {
            System.out.println("Nome inválido.");
            return;
        }
        File arquivo = new File(diretorio, nome + ".txt");
        try {
            if (!arquivo.createNewFile()) {
                System.out.println("Não criado: o arquivo já existe.");
                return;
            }
            System.out.print("Texto do arquivo: ");
            try (PrintStream saida = new PrintStream(arquivo, "UTF-8")) {
                saida.println(scan.nextLine());
                System.out.println(saida.checkError() ? "Erro ao gravar." : "Arquivo criado.");
            }
        } catch (IOException e) {
            System.out.println("Erro ao criar o arquivo: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Caminho do diretório: ");
        String caminho = scan.nextLine().trim();
        if (caminho.isEmpty()) {
            System.out.println("Caminho vazio.");
            return;
        }
        File diretorio = new File(caminho);
        String opcao;

        do {
            System.out.println("\n1-Verificar  2-Criar diretório  3-Listar  4-Detalhes  5-Novo arquivo  0-Sair");
            System.out.print("Opção: ");
            opcao = scan.nextLine().trim();

            switch (opcao) {
                case "1":
                    System.out.println(diretorio.isDirectory() ? "O diretório existe." : "O diretório não existe.");
                    break;
                case "2":
                    if (diretorio.exists()) {
                        System.out.println("Não criado: já existe um arquivo ou diretório nesse caminho.");
                    } else {
                        System.out.println(diretorio.mkdirs() ? "Diretório criado." : "Não foi possível criar.");
                    }
                    break;
                case "3":
                    listar(diretorio, false);
                    break;
                case "4":
                    listar(diretorio, true);
                    break;
                case "5":
                    criarArquivo(diretorio, scan);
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
