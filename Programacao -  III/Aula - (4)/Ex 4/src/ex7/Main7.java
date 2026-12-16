package ex7;

import ex7.enums.NivelAtleta;
import ex7.interfaces.Ciclista;
import ex7.interfaces.Corredor;
import ex7.interfaces.Nadador;
import ex7.modelo.Atleta;
import ex7.modelo.CorredorProfissional;
import ex7.modelo.NadadorProfissional;
import ex7.modelo.Triatleta;

// Exercício 7 - Plataforma Esportiva
public class Main7 {
    public static void main(String[] args) {
        Atleta[] atletas = {
                new CorredorProfissional("Lucas", 28, NivelAtleta.PROFISSIONAL),
                new NadadorProfissional("Julia", 24, NivelAtleta.PROFISSIONAL),
                new Triatleta("Pedro", 31, NivelAtleta.AMADOR),
                new Triatleta("Sofia", 19, NivelAtleta.NOVATO)
        };

        for (Atleta atleta : atletas) {
            atleta.exibirInformacoes();

            // Um mesmo objeto pode passar em mais de um teste (múltiplas interfaces)
            if (atleta instanceof Corredor) {
                Corredor corredor = (Corredor) atleta;
                corredor.correr();
            }
            if (atleta instanceof Nadador) {
                Nadador nadador = (Nadador) atleta;
                nadador.nadar();
            }
            if (atleta instanceof Ciclista) {
                Ciclista ciclista = (Ciclista) atleta;
                ciclista.pedalar();
            }
            System.out.println();
        }

        // Testes das validações
        try {
            new Triatleta("", 20, NivelAtleta.NOVATO);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        try {
            new Triatleta("Teste", -1, NivelAtleta.NOVATO);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
