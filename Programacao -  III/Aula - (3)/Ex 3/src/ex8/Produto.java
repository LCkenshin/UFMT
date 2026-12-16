package ex8;

import java.util.Objects;

public class Produto {
    private String nome;
    private double preco;
    private String codigoBarras;

    public Produto(String nome, double preco, String codigoBarras) {
        this.nome = nome;
        this.preco = preco;
        this.codigoBarras = codigoBarras;
    }

    @Override
    public String toString() {
        return String.format("Nome: %s | Preço: R$ %.2f", nome, preco) + " | Código: " + codigoBarras;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Produto)) {
            return false;
        }
        Produto outro = (Produto) obj;
        return Objects.equals(codigoBarras, outro.codigoBarras);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigoBarras);
    }
}
