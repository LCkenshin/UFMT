package ex7;

import java.util.Scanner;

public class Main7 {
    public static void main(String[] args) {
        // Parte 1: exemplos da aula
        Conta c1 = new Conta(1, "Jao", 0);
        Conta c2 = new Conta(2, "Hozier");
        c1.depositar(100);
        System.out.println(c1 + " | Saque de 50: " + c1.sacar(50) + " | Saldo: " + c1.getSaldo());
        System.out.println(c1 + " é igual a " + c2 + "? " + c1.equals(c2));

        ContaEspecial especial = new ContaEspecial(3, "Maria", 100.00);
        System.out.println(especial + " | Saque de 80: " + especial.sacar(80) + " | Saldo: " + especial.getSaldo());

        ContaPoupanca poupanca = new ContaPoupanca(4, "Carla");
        poupanca.depositar(1000);
        poupanca.reajustar(0.05);
        System.out.println(poupanca + " | Saldo reajustado: " + poupanca.getSaldo());

        c1.imprimirTipoConta("teste");

        // Polimorfismo (UsaContaPolimorfa)
        Conta c = null;
        Scanner scan = new Scanner(System.in);
        System.out.println("\nQual tipo de conta deseja criar para José?");
        System.out.println("1 - Conta");
        System.out.println("2 - Conta especial");
        System.out.println("3 - Conta poupança");
        int opcao = scan.nextInt();
        switch (opcao) {
            case 1:
                c = new Conta(1, "José");
                break;
            case 2:
                c = new ContaEspecial(1, "José", 100.00);
                break;
            case 3:
                c = new ContaPoupanca(1, "José");
                break;
            default:
                System.out.println("Opção inválida");
        }
        if (c != null) {
            c.imprimirTipoConta();
        }

        // Parte 2 (itens a-d): loja
        System.out.println("\n--- Loja ---");
        Loja.main(args);
    }
}
