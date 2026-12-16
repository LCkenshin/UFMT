package ex1;

public class Livro {
    String titulo;
    String autor;

    public Livro() {
        this.titulo = "Sem título";
        this.autor = "Autor desconhecido";
    }

    public Livro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    public void exibirDados() {
        System.out.println("Título: " + titulo + " | Autor: " + autor);
    }
}
