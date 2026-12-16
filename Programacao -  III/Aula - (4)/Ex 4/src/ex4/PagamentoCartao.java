package ex4;

public class PagamentoCartao implements Pagamento {
    @Override
    public void processarPagamento(double valor) {
        System.out.printf("Pagamento de R$ %.2f aprovado no cartão%n", valor);
    }

    @Override
    public void cancelarPagamento() {
        System.out.println("Compra no cartão estornada");
    }
}
