package ex3;

public class Main3 {
    public static void main(String[] args) {
        Aluno aluno = new Aluno("Maria Silva", 20, "2026001");
        System.out.println(aluno.getNome() + " | " + aluno.getIdade() + " | " + aluno.getMatricula());

        aluno.setNome("Maria Souza");
        aluno.setIdade(21);
        aluno.setMatricula("2026002");
        System.out.println(aluno.getNome() + " | " + aluno.getIdade() + " | " + aluno.getMatricula());
    }
}
