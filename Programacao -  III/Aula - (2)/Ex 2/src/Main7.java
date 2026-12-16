public class Main7 {
    public static void main(String[] args) {
        CadastroPessoa cadastro = new CadastroPessoa();

        // 4 nomes validos
        cadastro.cadastrar("Mariana");
        cadastro.cadastrar("Pedro");
        cadastro.cadastrar("Lucas");
        cadastro.cadastrar("Julia");

        // Exemplo de nome invalido para testar a validação
        cadastro.cadastrar("  Al ");

        String[] buscas = {"PEDRO", "Carlos"};
        for (String busca : buscas) {
            if (CadastroPessoa.buscar(cadastro.nomes, busca)) {
                System.out.println(busca + " foi encontrado.");
            } else {
                System.out.println(busca + " nao foi encontrado.");
            }
        }
    }
}
