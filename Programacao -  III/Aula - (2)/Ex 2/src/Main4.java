public class Main4 {
    public static void main(String[] args) {
        String frase = "   Programação Orientada a Objetos com Java   ";

        String tratada = frase.trim();
        System.out.println("Sem espaços nas pontas: " + tratada);
        System.out.println("Quantidade de caracteres: " + tratada.length());
        System.out.println("Maiúsculas: " + tratada.toUpperCase());
        System.out.println("Substituição: " + tratada.replace("Java", "Linguagem Java"));
        System.out.println("Caractere no índice 5: " + tratada.charAt(5));
    }
}
