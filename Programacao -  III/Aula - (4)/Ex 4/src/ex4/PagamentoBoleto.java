package ex4;

public class PagamentoBoleto implements Pagamento {
    @Override
    public void processarPagamento(double valor) {
        System.out.printf("Boleto de R$ %.2f gerado, aguardando compensação%n", valor);
    }

    @Override
    public void cancelarPagamento() {
        System.out.println("Boleto cancelado");
    }
}
