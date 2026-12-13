package academy.devdojo.maratonajava.javacore.Bintroducaoclasses.dominio;

public class Funcionario {
    public String nome;
    public int idade;
    public double[] salarios;

    public void imprimir() {
        System.out.println("Nome: " + this.nome + "\nIdade: " + this.idade + "\nSalários: ");
        for (double salario : salarios) {
            System.out.print(salario + " ");
        }
        System.out.println("\n");
    }

    public void imprimeMediaSalario() {
        double soma = 0;
        for (double salario : salarios) {
            soma += salario;
        }

        System.out.println("Média salarial: "+soma / salarios.length);
    }
}
