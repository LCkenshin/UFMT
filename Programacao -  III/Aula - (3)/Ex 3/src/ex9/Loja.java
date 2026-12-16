package ex9;

import java.util.Arrays;

public class Loja {
    public static void main(String[] args) {
        Produto[] produtos = {
                new Livro("O Hobbit", 49.90, "7890000000001", "J. R. R. Tolkien"),
                new CD("Acústico", 29.90, "7890000000002", 14),
                new DVD("Matrix", 39.90, "7890000000003", 136),
                new Livro("Capitães da Areia", 35.00, "7890000000004", "Jorge Amado"),
                new CD("Clássicos do Samba", 24.50, "7890000000005", 12)
        };

        imprimir(produtos);

        // Duas cópias do DVD Matrix: uma com o mesmo código e outra com código diferente
        Produto mesmoCodigo = new DVD("Matrix", 39.90, "7890000000003", 136);
        Produto outroCodigo = new DVD("Matrix", 39.90, "7890000000099", 136);

        System.out.println("\nBusca com o mesmo código:");
        buscar(mesmoCodigo, produtos);
        System.out.println("Busca com código diferente:");
        buscar(outroCodigo, produtos);

        Arrays.sort(produtos);
        System.out.println("\nOrdenado por nome:");
        imprimir(produtos);

        Produto.ordenarPorPreco = true;
        Arrays.sort(produtos);
        System.out.println("\nOrdenado por preço:");
        imprimir(produtos);
    }

    static void imprimir(Produto[] produtos) {
        for (Produto produto : produtos) {
            System.out.println(produto);
        }
    }

    static void buscar(Produto procurado, Produto[] produtos) {
        for (int i = 0; i < produtos.length; i++) {
            if (produtos[i].equals(procurado)) {
                System.out.println("Produto encontrado na posição " + i);
                return;
            }
        }
        System.out.println("Produto não encontrado");
    }
}
