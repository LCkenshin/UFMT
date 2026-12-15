public class Main5 {
    public static void main(String[] args){
        // Verdadeiro
        // Valido (entre 0 e 10) -> true
        // Invalido (maior ou menor do que 10) -> false
        int num1 = 5;   
        int num2 = 15;  
        int num3 = -3; 
        
        boolean bool1 = !(num1 > 10 || num1 < 0);
        boolean bool2 = !(num2 > 10 || num2 < 0);
        boolean bool3 = !(num3 > 10 || num3 < 0);

        // Valida e exibe o resultado da primeira variavel
        if (bool1) {
            System.out.println("Variavel 1 (" + num1 + "): verdadeira (true)");
        } else {
            System.out.println("Variavel 1 (" + num1 + "): falsa (false)");
        }

        // Valida e exibe o resultado da segunda variavel
        if (bool2) {
            System.out.println("Variavel 2 (" + num2 + "): verdadeira (true)");
        } else {
            System.out.println("Variavel 2 (" + num2 + "): falsa (false)");
        }

        // Valida e exibe o resultado da terceira variavel
        if (bool3) {
            System.out.println("Variavel 3 (" + num3 + "): verdadeira (true)");
        } else {
            System.out.println("Variavel 3 (" + num3 + "): falsa (false)");
        }



    }
}
