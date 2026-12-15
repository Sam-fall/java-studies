package academy.devdojo.maratonajava.javacore.Csobrecargametodos.test;

import academy.devdojo.maratonajava.javacore.Csobrecargametodos.dominio.Anime;

public class AnimeTest01 {
    static void main() {
        Anime anime01 = new Anime();
        anime01.init("Naruto", "TV", 43);
        anime01.imprime();
    }
}
