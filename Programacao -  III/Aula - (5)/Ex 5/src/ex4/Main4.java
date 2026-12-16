package ex4;

import java.util.Scanner;

// Exercício 4
public class Main4 {
    public static void main(String[] args) {
        String[] nomes = {"Ana", "Bruno", "Carla", "Diego", "Eduarda"};
        Scanner scan = new Scanner(System.in);

        while (true) {
            System.out.print("Digite um índice (ou \"sair\"): ");
            String texto = scan.nextLine().trim();
            if (texto.equalsIgnoreCase("sair")) {
                break;
            }
            try {
                int indice = Integer.parseInt(texto);
                System.out.println("Nome: " + nomes[indice]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Posição inexistente. Use um índice de 0 a " + (nomes.length - 1) + ".");
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro.");
            }
        }
    }
}
