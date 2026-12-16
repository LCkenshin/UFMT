package ex9;

public class CD extends Produto {
    private int faixas;

    public CD(String nome, double preco, String codigoBarras, int faixas) {
        super(nome, preco, codigoBarras);
        this.faixas = faixas;
    }

    @Override
    public String toString() {
        return super.toString() + " | Faixas: " + faixas;
    }
}
