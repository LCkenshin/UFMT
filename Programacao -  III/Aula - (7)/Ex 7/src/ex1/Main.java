package ex1;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

// Exercício 1
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Caminho do arquivo de texto: ");
        String caminho = scan.nextLine().trim();

        // try-with-resources fecha os fluxos automaticamente
        try (FileInputStream entrada = new FileInputStream(caminho);
             InputStreamReader leitor = new InputStreamReader(entrada, StandardCharsets.UTF_8);
             BufferedReader buffer = new BufferedReader(leitor)) {
            String linha;
            while ((linha = buffer.readLine()) != null) {
                System.out.println(linha);
            }
        } catch (IOException e) {
            System.out.println("Não foi possível abrir ou ler o arquivo: " + e.getMessage());
        }
    }
}
