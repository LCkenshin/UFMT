package ex1;

public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro();
        Livro livro2 = new Livro("Dom Casmurro", "Machado de Assis");

        livro1.exibirDados();
        livro2.exibirDados();
    }
}
