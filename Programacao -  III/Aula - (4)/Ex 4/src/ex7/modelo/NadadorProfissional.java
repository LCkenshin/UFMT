package ex7.modelo;

import ex7.enums.NivelAtleta;
import ex7.interfaces.Nadador;

public class NadadorProfissional extends Atleta implements Nadador {
    public NadadorProfissional(String nome, int idade, NivelAtleta nivel) {
        super(nome, idade, nivel);
    }

    @Override
    public void exibirModalidades() {
        System.out.println("Modalidades: natação");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando");
    }
}
