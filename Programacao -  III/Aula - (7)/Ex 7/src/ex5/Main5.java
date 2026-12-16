package ex5;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

// Exercício 5
public class Main5 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Caminho do arquivo de texto: ");
        String caminho = scan.nextLine().trim();

        try (BufferedReader buffer = new BufferedReader(
                new InputStreamReader(new FileInputStream(caminho), StandardCharsets.UTF_8))) {
            int linhas = 0;
            int palavras = 0;
            int caracteres = 0; // não conta as quebras de linha
            String maior = "";
            String linha;

            while ((linha = buffer.readLine()) != null) {
                linhas++;
                caracteres += linha.length();
                if (!linha.trim().isEmpty()) {
                    palavras += linha.trim().split("\\s+").length;
                }
                if (linha.length() > maior.length()) {
                    maior = linha;
                }
            }

            System.out.println("Linhas: " + linhas);
            System.out.println("Palavras: " + palavras);
            System.out.println("Caracteres: " + caracteres);
            System.out.println("Maior linha: " + maior);
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }
    }
}
