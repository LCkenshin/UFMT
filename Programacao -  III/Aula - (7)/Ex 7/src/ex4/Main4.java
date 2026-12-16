package ex4;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

// Exercício 4
public class Main4 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Arquivo de origem: ");
        String origem = scan.nextLine().trim();
        System.out.print("Arquivo de destino: ");
        String destino = scan.nextLine().trim();

        try {
            // Copiar um arquivo sobre ele mesmo apagaria o conteúdo
            if (new File(origem).getCanonicalFile().equals(new File(destino).getCanonicalFile())) {
                System.out.println("Origem e destino não podem ser o mesmo arquivo.");
                return;
            }

            try (FileInputStream entrada = new FileInputStream(origem);
                 FileOutputStream saida = new FileOutputStream(destino)) {
                byte[] bloco = new byte[4096];
                int lidos;
                while ((lidos = entrada.read(bloco)) != -1) {
                    saida.write(bloco, 0, lidos);
                }
            }
            System.out.println("Cópia concluída.");
        } catch (IOException e) {
            System.out.println("Erro na cópia: " + e.getMessage());
        }
    }
}
