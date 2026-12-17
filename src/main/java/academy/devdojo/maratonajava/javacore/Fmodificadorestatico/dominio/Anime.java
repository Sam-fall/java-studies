package academy.devdojo.maratonajava.javacore.Fmodificadorestatico.dominio;

public class Anime {
    private String nome;
    private static int[] episodios;

    // Ordem de execução de um objeto
    // 0 - Bloco de inicialização é executado, quando a JVM carregar a classe
    // 1 - Aloca espaço em memória para objeto
    // 2 - Cada atributo de classe é criado e inicializado com valores default ou quer for passado
    // 3 - Bloco de inicialização é executado
    // 4- Construtor é executado

    static {
        System.out.println("Dentro do bloco de inicialização estático 1");
    }

    {
        System.out.println("Dentro do bloco de inicialização não estático 1");
    }

    static { // Bloco de inicialização
        System.out.println("Dentro do bloco de inicialização  estático 2");
        episodios = new int[100];
        for (int i = 0; i < episodios.length; i++) {
            episodios[i] = i + 1;
        }
    }

    public Anime(String nome) { // Construtor
        this.nome = nome;
    }

    public Anime() {
        for (int episodio : Anime.episodios) {
            System.out.print(episodio + " ");
        }
        System.out.println();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public static void setEpisodios(int[] episodios) {
        Anime.episodios = episodios;
    }

    public static int[] getEpisodios() {
        return Anime.episodios;
    }
}
