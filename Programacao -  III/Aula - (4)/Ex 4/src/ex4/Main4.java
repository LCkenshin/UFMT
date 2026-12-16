package ex4;

// Exercício 4 - Pagamentos com Interfaces
public class Main4 {
    public static void main(String[] args) {
        Pagamento[] pagamentos = {new PagamentoCartao(), new PagamentoPix(), new PagamentoBoleto()};

        for (Pagamento pagamento : pagamentos) {
            pagamento.processarPagamento(150.00);
            pagamento.cancelarPagamento();
        }
    }
}
