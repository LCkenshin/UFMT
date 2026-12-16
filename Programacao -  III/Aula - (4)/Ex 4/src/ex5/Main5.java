package ex5;

// Exercício 5 - Status de Pedido
public class Main5 {
    public static void main(String[] args) {
        Pedido p1 = new Pedido(1, 80);
        Pedido p2 = new Pedido(2, 150);
        Pedido p3 = new Pedido(3, 220);

        p2.alterarStatus(StatusPedido.PAGO);
        p3.alterarStatus(StatusPedido.ENVIADO);

        p1.exibirMensagem();
        p2.exibirMensagem();
        p3.exibirMensagem();

        p3.alterarStatus(StatusPedido.ENTREGUE);
        p3.exibirMensagem();
        p1.alterarStatus(StatusPedido.CANCELADO);
        p1.exibirMensagem();
    }
}
