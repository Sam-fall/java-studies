package academy.devdojo.maratonajava.javacore.Eblocosinicializacao.dominio;

public class Anime {
    private String nome;
    private int[] episodios;

    // Ordem de execução de um objeto
    // 0 - Bloco de inicialização é executado, quando a JVM carregar a classe
    // 1 - Aloca espaço em memória para objeto
    // 2 - Cada atributo de classe é criado e inicializado com valores default ou quer for passado
    // 3 - Bloco de inicialização é executado
    // 4- Construtor é executado

    { // Bloco de inicialização
        System.out.println("Dentro do bloco de inicialização");
        episodios = new int[100];
        for (int i = 0; i < episodios.length; i++) {
            episodios[i] = i + 1;
        }
    }

    public Anime(String nome) { // Construtor
        this.nome = nome;
    }

    public Anime() {
        System.out.println(episodios);
        for (int episodio : episodios) {
            System.out.println(episodio + " ");
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int[] getEpisodios() {
        return episodios;
    }

    public void setEpisodios(int[] episodios) {
        this.episodios = episodios;
    }
}
