package ex2;

import java.util.Scanner;

// Exercício 2 - Funcionários com Classes Abstratas
public class Main2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Informe a comissão em reais: ");
        double comissao = Double.parseDouble(scan.nextLine().trim().replace(",", "."));

        Funcionario clt = new FuncionarioCLT("Carla", "001", 3000);
        Funcionario comissionado = new FuncionarioComissionado("Diego", "002", 2000, comissao);

        clt.exibir();
        comissionado.exibir();
    }
}
