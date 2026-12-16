public class Produto {
    int id;
    String nome;
    double preco;

    public Produto(int id, String nome, double preco) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    public void aplicarDesconto(double porcentagem) {
        preco -= preco * porcentagem / 100;
    }

    public void exibirDetalhes() {
        System.out.printf("ID: %d | Nome: %s | Preço: R$ %.2f%n", id, nome, preco);
    }
}
