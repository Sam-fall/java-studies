package academy.devdojo.maratonajava.javacore.Gassociacao.test;

import academy.devdojo.maratonajava.javacore.Gassociacao.dominio.Jogador;
import academy.devdojo.maratonajava.javacore.Gassociacao.dominio.Time;

public class JogadorTest03 {
    static void main() {
        Jogador jogador01 = new Jogador("Cafu");
        Jogador jogador02 = new Jogador("Pelé");
        Jogador jogador03 = new Jogador("Romário");
        Time time = new Time("Brasil");
        Jogador[] jogadores = {jogador01, jogador02, jogador03};

        jogador01.setTime(time);
        jogador02.setTime(time);
        jogador03.setTime(time);

        time.setJogadores(jogadores);

        System.out.println("--- Jogador ---");
        jogador01.imprime();
        System.out.println("--- Jogador ---");
        jogador02.imprime();
        System.out.println("--- Jogador ---");
        jogador03.imprime();

        System.out.println("--- Time ---");
        time.imprimir();
    }
}
