package academy.devdojo.maratonajava.javacore.Bintroducaoclasses.dominio;

public class Pessoa {
    private String nome;
    private int idade;

    public void imprime() {
        System.out.println("Nome: " + this.nome + "\nIdade:" + this.idade);
    }

    public int getIdade() {
        return idade;
    }

    public String getNome() {
        return nome;
    }

    public void setIdade(int idade) {
        if (idade < 0) {
            System.out.println("Idade invalida: " + idade);
            return;
        }
        this.idade = idade;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
