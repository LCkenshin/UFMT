package ex7.modelo;

import ex7.enums.NivelAtleta;
import ex7.interfaces.Corredor;

public class CorredorProfissional extends Atleta implements Corredor {
    public CorredorProfissional(String nome, int idade, NivelAtleta nivel) {
        super(nome, idade, nivel);
    }

    @Override
    public void exibirModalidades() {
        System.out.println("Modalidades: corrida");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " está correndo");
    }
}
