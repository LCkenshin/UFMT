package ex4;

public class PagamentoPix implements Pagamento {
    @Override
    public void processarPagamento(double valor) {
        System.out.printf("Pix de R$ %.2f recebido na hora%n", valor);
    }

    @Override
    public void cancelarPagamento() {
        System.out.println("Pix devolvido ao pagador");
    }
}
