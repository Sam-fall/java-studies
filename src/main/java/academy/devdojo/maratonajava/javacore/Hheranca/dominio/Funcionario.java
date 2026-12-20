package academy.devdojo.maratonajava.javacore.Hheranca.dominio;

public class Funcionario extends Pessoa {
    private double salario;

    static {
        System.out.println("Dentro do bloco de inicialização estático de Funcionário");
    }

    {
        System.out.println("Dentro do bloco de inicialização de Funcionário 1");
    }

    {
        System.out.println("Dentro do bloco de inicialização de Funcionário 2");
    }

    public Funcionario(String nome, String cpf) {
        // Assim como o this(); o super tem q ser a primeira linha,
        // Não é possível usar o this() e super() no memo lugar, pois um dos dois
        // vai quebra a regar de ser a primeira instrução
        super(nome, cpf);

        System.out.println("Dentro do construtor funcionário");
    }

    public void imprime() {
        super.imprime();
        System.out.println("Salário: " + salario);
    }

//    public rebicoPagamento(){
//        System.out.println("Eu "+this.nome+" recebi o salário no valor de: "+this.salario);
//
//    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}
