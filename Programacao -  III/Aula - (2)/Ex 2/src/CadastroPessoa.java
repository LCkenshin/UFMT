import java.util.ArrayList;
import java.util.Iterator;

public class CadastroPessoa {
    ArrayList<String> nomes = new ArrayList<>();

    public static boolean validarNome(String nome) {
        // trim() evita que um nome só com espaços seja aceito
        return nome != null && nome.trim().length() >= 3;
    }

    public void cadastrar(String nome) {
        if (validarNome(nome)) {
            nomes.add(nome.trim());
            System.out.println("Cadastrado: " + nome.trim());
        } else {
            System.out.println("Nome inválido: \"" + nome + "\"");
        }
    }

    public static boolean buscar(ArrayList<String> lista, String busca) {
        Iterator<String> it = lista.iterator();
        while (it.hasNext()) {
            if (it.next().equalsIgnoreCase(busca)) {
                return true;
            }
        }
        return false;
    }
}
