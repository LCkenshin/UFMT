package ex6;

public class Usuario {
    private String nome;
    private NivelAcesso nivel;

    public Usuario(String nome, NivelAcesso nivel) {
        this.nome = nome;
        this.nivel = nivel;
    }

    public boolean verificarPermissao(String recurso) {
        switch (recurso) {
            case "CONSULTAR":
                return true;
            case "EDITAR":
                return nivel == NivelAcesso.INTERMEDIARIO || nivel == NivelAcesso.ADMIN;
            case "GERENCIAR_USUARIOS":
                return nivel == NivelAcesso.ADMIN;
            default:
                return false;
        }
    }

    @Override
    public String toString() {
        return nome + " (" + nivel + ")";
    }
}
