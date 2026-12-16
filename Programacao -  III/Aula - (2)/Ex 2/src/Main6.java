import java.util.ArrayList;
import java.util.Iterator;

public class Main6 {
    public static void main(String[] args) {
        ArrayList<ContaBancaria> contas = new ArrayList<>();
        contas.add(new ContaBancaria(101, "Ana Souza", 1500.00));
        contas.add(new ContaBancaria(102, "Bruno Lima", 2300.50));
        contas.add(new ContaBancaria(103, "Carla Mendes", 870.25));

        double total = 0;
        Iterator<ContaBancaria> it = contas.iterator();
        while (it.hasNext()) {
            ContaBancaria conta = it.next();
            System.out.println("Conta: " + conta.numero + " | Titular: " + conta.titular);
            total += conta.saldo;
        }

        System.out.printf("Saldo total do banco: R$ %.2f%n", total);
    }
}
