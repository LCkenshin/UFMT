package ex6;

// Exercício 6 - Sistema de Acesso
public class Main6 {
    public static void main(String[] args) {
        Usuario[] usuarios = {
                new Usuario("Ana", NivelAcesso.BASICO),
                new Usuario("Bruno", NivelAcesso.INTERMEDIARIO),
                new Usuario("Carla", NivelAcesso.ADMIN)
        };
        String[] recursos = {"CONSULTAR", "EDITAR", "GERENCIAR_USUARIOS"};

        for (Usuario usuario : usuarios) {
            for (String recurso : recursos) {
                String resultado = usuario.verificarPermissao(recurso) ? "permitido" : "negado";
                System.out.println(usuario + " - " + recurso + ": " + resultado);
            }
        }
    }
}
