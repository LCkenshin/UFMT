package ex6;

public class ContaBancaria {
    private int numero;

    public ContaBancaria(int numero) {
        this.numero = numero;
    }

    @Override
    public String toString() {
        return "ContaBancaria [numero=" + numero + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContaBancaria)) {
            return false;
        }
        ContaBancaria outra = (ContaBancaria) obj;
        return numero == outra.numero;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(numero);
    }
}
