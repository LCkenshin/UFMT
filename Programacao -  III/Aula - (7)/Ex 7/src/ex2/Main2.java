package ex2;

import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.util.Scanner;

// Exercício 2
public class Main2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        try (PrintStream saida = new PrintStream("anotacoes.txt", "UTF-8")) {
            System.out.println("Digite as anotações (FIM para encerrar):");
            while (true) {
                String linha = scan.nextLine();
                if (linha.trim().equalsIgnoreCase("FIM")) {
                    break;
                }
                saida.println(linha);
            }

            // PrintStream não lança IOException: os erros são verificados com checkError()
            if (saida.checkError()) {
                System.out.println("Ocorreu um problema durante a gravação.");
            } else {
                System.out.println("Gravação concluída em anotacoes.txt, sem problemas.");
            }
        } catch (FileNotFoundException | UnsupportedEncodingException e) {
            System.out.println("Não foi possível criar o arquivo: " + e.getMessage());
        }
    }
}
