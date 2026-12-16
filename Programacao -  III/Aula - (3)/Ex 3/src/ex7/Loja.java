package ex7;

public class Loja {
    public static void main(String[] args) {
        Produto[] produtos = {
                new Livro("O Hobbit", 49.90, "J. R. R. Tolkien"),
                new CD("Acústico", 29.90, 14),
                new DVD("Matrix", 39.90, 136),
                new Livro("Capitães da Areia", 35.00, "Jorge Amado"),
                new CD("Clássicos do Samba", 24.50, 12)
        };

        imprimir(produtos);
    }

    static void imprimir(Produto[] produtos) {
        for (Produto produto : produtos) {
            System.out.println(produto);
        }
    }
}
