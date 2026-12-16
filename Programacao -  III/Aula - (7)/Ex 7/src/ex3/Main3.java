package ex3;

import java.io.File;
import java.util.Scanner;

// Exercício 3
public class Main3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Caminho: ");
        String caminho = scan.nextLine().trim();
        File recurso = new File(caminho);

        if (!recurso.exists()) {
            System.out.println("O recurso não existe.");
            return;
        }

        System.out.println("Caminho absoluto: " + recurso.getAbsolutePath());
        if (recurso.isFile()) {
            System.out.println("É um arquivo de " + recurso.length() + " bytes.");
        } else if (recurso.isDirectory()) {
            System.out.println("É um diretório. Conteúdo:");
            File[] itens = recurso.listFiles();
            if (itens == null) {
                System.out.println("Não foi possível listar o diretório.");
                return;
            }
            for (File item : itens) {
                System.out.println((item.isDirectory() ? "[DIR] " : "[ARQ] ") + item.getName());
            }
        }
    }
}
