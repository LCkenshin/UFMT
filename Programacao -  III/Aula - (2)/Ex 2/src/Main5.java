public class Main5 {
    public static void main(String[] args) {
        Produto p1 = new Produto(1, "Teclado", 150.00);
        Produto p2 = new Produto(2, "Monitor", 900.00);

        p1.aplicarDesconto(10);
        p2.aplicarDesconto(15);

        p1.exibirDetalhes();
        p2.exibirDetalhes();
    }
}
