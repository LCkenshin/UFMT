package ex5;

// Exercício 5
public class Main5 {
    // throw: comando usado dentro do método para LANÇAR uma exceção.
    // throws: usado na assinatura para AVISAR que o método pode propagar uma exceção.
    // Aqui usamos Exception (verificada), então o throws é obrigatório.
    static void validarIdade(int idade) throws Exception {
        if (idade < 0) {
            throw new Exception("A idade não pode ser negativa: " + idade);
        }
    }

    static void cadastrar(int idade) {
        try {
            validarIdade(idade);
            System.out.println("Idade válida: " + idade);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        cadastrar(20);
        cadastrar(-3);
    }
}
