package ex5;

import java.util.HashSet;
import java.util.Scanner;

// Exercício 5
public class Main5 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        HashSet<String> participantes = new HashSet<>();

        while (true) {
            System.out.print("Nome do participante (ou \"fim\"): ");
            String nome = scan.nextLine().trim();
            if (nome.equalsIgnoreCase("fim")) {
                break;
            }
            // add() retorna false quando o nome já está no conjunto (não duplica)
            if (!nome.isEmpty() && !participantes.add(nome)) {
                System.out.println(nome + " já estava inscrito.");
            }
        }

        System.out.println("\nParticipantes:");
        for (String participante : participantes) {
            System.out.println(participante);
        }
        System.out.println("Total de participantes distintos: " + participantes.size());

        System.out.print("Verificar inscrição de: ");
        String consulta = scan.nextLine().trim();
        System.out.println(participantes.contains(consulta) ? consulta + " está inscrito." : consulta + " não está inscrito.");
    }
}
