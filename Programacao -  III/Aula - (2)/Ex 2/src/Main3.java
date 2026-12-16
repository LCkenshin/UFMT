import java.util.ArrayList;
import java.util.Iterator;

public class Main3 {
    public static void main(String[] args) {
        ArrayList<String> alunos = new ArrayList<>();
        alunos.add("Ana");
        alunos.add("Bruno");
        alunos.add("Carla");

        System.out.println("Lista de alunos:");
        listar(alunos);

        // Remocao segura usando o Iterator
        Iterator<String> it = alunos.iterator();
        while (it.hasNext()) {
            if (it.next().equals("Carla")) {
                it.remove();
            }
        }

        // Saida lista atualizada
        System.out.println("\nLista atualizada:");
        listar(alunos);
    }

    static void listar(ArrayList<String> lista) {
        Iterator<String> it = lista.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
