package ex3;

// Exercício 3 - Triatleta e Interfaces
public class Main3 {
    public static void main(String[] args) {
        Triatleta[] triatletas = {new Triatleta("Marina"), new Triatleta("Paulo")};

        for (Triatleta t : triatletas) {
            t.mostrarModalidades();
            t.correr();
            t.nadar();
            t.pedalar();
        }
    }
}
