package ex1;

public class Main {
    public static void main(String[] args) {
        ContaBancaria corrente = new ContaCorrente("Ana", 100);
        ContaBancaria poupanca = new ContaPoupanca("Bruno", 200);

        corrente.depositar(50);
        corrente.sacar(30);
        corrente.sacar(120); // inválido: com a taxa, passa do saldo

        poupanca.depositar(100);
        poupanca.sacar(300);
        poupanca.sacar(10); // invalido: não há mais saldo
        poupanca.sacar(-5); // invalido: valor negativo

        System.out.printf("Saldo final de %s: R$ %.2f%n", corrente.getTitular(), corrente.getSaldo());
        System.out.printf("Saldo final de %s: R$ %.2f%n", poupanca.getTitular(), poupanca.getSaldo());
    }
}
