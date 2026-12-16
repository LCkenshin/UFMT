package ex7;

import java.util.Scanner;

// Exercício 7
public class Main7 {
    static void validarNome(String nome) throws IllegalArgumentException {
        if (nome.isEmpty()) {
            throw new IllegalArgumentException("o nome não pode ser vazio.");
        }
    }

    static int validarIdade(String texto) throws IllegalArgumentException {
        int idade = Integer.parseInt(texto.trim());
        if (idade < 0) {
            throw new IllegalArgumentException("a idade não pode ser negativa.");
        }
        return idade;
    }

    static double validarNota(String texto) throws IllegalArgumentException {
        double nota = Double.parseDouble(texto.trim().replace(",", "."));
        // escrito assim para rejeitar também o valor "NaN"
        if (!(nota >= 0 && nota <= 10)) {
            throw new IllegalArgumentException("a nota deve estar entre 0 e 10.");
        }
        return nota;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int aceitos = 0;
        int rejeitados = 0;

        while (true) {
            System.out.print("\nNome (ou \"fim\" para encerrar): ");
            String nome = scan.nextLine().trim();
            if (nome.equalsIgnoreCase("fim")) {
                break;
            }
            System.out.print("Idade: ");
            String idade = scan.nextLine();
            System.out.print("Nota: ");
            String nota = scan.nextLine();

            try {
                validarNome(nome);
                validarIdade(idade);
                validarNota(nota);
                aceitos++;
                System.out.println("Cadastro ACEITO.");
            } catch (NumberFormatException e) {
                rejeitados++;
                System.out.println("Cadastro REJEITADO: idade e nota devem ser números.");
            } catch (IllegalArgumentException e) {
                rejeitados++;
                System.out.println("Cadastro REJEITADO: " + e.getMessage());
            } finally {
                System.out.println("Tentativa de cadastro finalizada.");
            }
        }

        System.out.println("\nAceitos: " + aceitos);
        System.out.println("Rejeitados: " + rejeitados);
    }
}
