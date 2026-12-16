package ex6;

public class Main6 {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria(1001);
        ContaBancaria conta2 = new ContaBancaria(1001);

        System.out.println("São iguais? " + conta1.equals(conta2));
        System.out.println(conta1);
    }
}
