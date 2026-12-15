public class Main2 {
    public static void main(String[] args){

        int i,A,B,C,N;
        A = 0;
        C = 0;
        B = 1;
        N = 10; // Numero de termos para exibir

        // O A + B, dps o A = B e B = (A+B);
        for (i = 0; i<N; i++){
           C = (A + B);

           A = B;
           B = C;

           System.out.println("Sequencia Fibonaci: " + C);
        }

    }
}
