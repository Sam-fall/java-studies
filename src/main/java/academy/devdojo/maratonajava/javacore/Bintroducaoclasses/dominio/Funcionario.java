package academy.devdojo.maratonajava.javacore.Bintroducaoclasses.dominio;

public class Funcionario {
    private String nome;
    private int idade;
    private double[] salarios;
    private double media;

    public void imprimir() {
        System.out.print("Nome: " + this.nome + "\nIdade: " + this.idade + "\nSalários: ");
        for (double salario : salarios) {
            System.out.print(salario + " ");
        }
        System.out.println("\n");
    }

    public void imprimeMediaSalario() {
        this.media = 0;
        for (double salario : salarios) {
            media += salario;
        }

        System.out.println("Média salarial: "+media / salarios.length);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double[] getSalarios() {
        return salarios;
    }

    public void setSalarios(double[] salarios) {
        this.salarios = salarios;
    }

    public double getMedia() {
        return media;
    }
}
