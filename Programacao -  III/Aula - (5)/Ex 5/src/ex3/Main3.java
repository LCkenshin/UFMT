package ex3;

// Exercício 3
public class Main3 {
    // IllegalArgumentException é não verificada: o throws não é obrigatório,
    // mas foi declarado para documentar que o método pode lançá-la
    static double calcularRaiz(int numero) throws IllegalArgumentException {
        if (numero < 0) {
            throw new IllegalArgumentException("Não existe raiz real de número negativo: " + numero);
        }
        return Math.sqrt(numero);
    }

    public static void main(String[] args) {
        int[] testes = {0, 25, -9};

        for (int numero : testes) {
            try {
                System.out.println("Raiz de " + numero + " = " + calcularRaiz(numero));
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }
}
