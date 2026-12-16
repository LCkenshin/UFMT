package ex1;

public class ContaCorrente extends ContaBancaria {
    private static final double TAXA_SAQUE = 1.00;

    public ContaCorrente(String titular, double saldo) {
        super(titular, saldo);
    }

    @Override
    public boolean sacar(double valor) {
        double total = valor + TAXA_SAQUE;
        if (valor <= 0 || total > saldo) {
            System.out.printf("Saque inválido de R$ %.2f para %s%n", valor, titular);
            return false;
        }
        saldo -= total;
        System.out.printf("Saque de R$ %.2f realizado por %s%n", valor, titular);
        return true;
    }

    @Override
    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Depósito inválido");
            return;
        }
        saldo += valor;
        System.out.printf("Depósito de R$ %.2f para %s%n", valor, titular);
    }
}
