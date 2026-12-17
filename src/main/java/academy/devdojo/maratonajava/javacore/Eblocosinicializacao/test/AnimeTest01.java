package academy.devdojo.maratonajava.javacore.Eblocosinicializacao.test;

import academy.devdojo.maratonajava.javacore.Eblocosinicializacao.dominio.Anime;

public class AnimeTest01 {
    static void main() {
        // A inicialização do objeto acontece antes da execução do construtor
        Anime anime01 = new Anime("Naruto");
        System.out.println(anime01.getEpisodios());

        for (int episodio : anime01.getEpisodios()) {
            System.out.print(episodio + " ");
        }


    }
}
