public class Main4 {
    public static void main(String[] args){
        // Numeros primos
        int N = 10;

        // Conta ate N
        for (int i = 1; i <= N; i++) {
            int num = 1;
            int divisores = 0;

            // Testa todos os divisores ate i
            while (num <= i) {
                if (i % num == 0) {
                    divisores++;
                }
                num++;
            }

            // Verifica a quantia de divisores de um N qualquer
            if (divisores == 2) {
                System.out.println(i + " é primo");
            } else {
                System.out.println(i + " não é primo");
            }
        }

    }
}
