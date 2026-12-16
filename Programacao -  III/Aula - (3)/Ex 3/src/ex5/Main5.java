package ex5;

public class Main5 {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        System.out.println("Dois inteiros: " + calc.somar(2, 3));
        System.out.println("Dois doubles: " + calc.somar(2.5, 3.7));
        System.out.println("Três inteiros: " + calc.somar(1, 2, 3));
    }
}
