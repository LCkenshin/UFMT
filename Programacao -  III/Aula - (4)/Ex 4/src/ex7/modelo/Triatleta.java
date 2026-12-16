package ex7.modelo;

import ex7.enums.NivelAtleta;
import ex7.interfaces.Corredor;
import ex7.interfaces.Nadador;
import ex7.interfaces.Ciclista;

public class Triatleta extends Atleta implements Corredor, Nadador, Ciclista {
    public Triatleta(String nome, int idade, NivelAtleta nivel) {
        super(nome, idade, nivel);
    }

    @Override
    public void exibirModalidades() {
        System.out.println("Modalidades: corrida, natação e ciclismo");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " está correndo");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando");
    }

    @Override
    public void pedalar() {
        System.out.println(getNome() + " está pedalando");
    }
}
