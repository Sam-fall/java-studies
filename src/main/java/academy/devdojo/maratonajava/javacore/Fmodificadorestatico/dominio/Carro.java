package academy.devdojo.maratonajava.javacore.Fmodificadorestatico.dominio;

public class Carro {
    private String nome;
    private double velocidadeMaxima;
    // ***Métodos static só pode ter atributos static, pois métodos static pode ser executado antes de existir um objeto
    // caso tenha um variável n static, isso quer dizer q esse atributo n static pode não exister quando executar o código e
    // quebra a lógica do código. Atributo static significa que ele não pertence mais ao objeto (instancia), mas a classe
    private static double velocidadeLimite = 250;

    public Carro(String nome, double velocidadeMaxima) {
        this.nome = nome;
        this.velocidadeMaxima = velocidadeMaxima;
    }

    public void imprimir() {
        System.out.println("=====================================");
        System.out.println("Nome: " + this.nome);
        System.out.println("Velocidade máxima: " + this.velocidadeMaxima);
        //por pertencer à classe n podemos fazer this.<nome_atro> temos que fazer: <nome_classe>.<nome_atributo>
        System.out.println("Velocidade limore: " + Carro.velocidadeLimite);

    }

    public static void setVelocidadeLimite(double velocidadeLimite) {
        //velocidadeLimite é um atributo de classe e não de instância, podemos usar o this.
        Carro.velocidadeLimite = velocidadeLimite;
    }

    public static double getVelocidadeLimite(){
        return Carro.velocidadeLimite;
        //ou... return velocidadeLimite;

    }


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getVelocidadeMaxima() {
        return velocidadeMaxima;
    }

    public void setVelocidadeMaxima(double velocidadeMaxima) {
        this.velocidadeMaxima = velocidadeMaxima;
    }


}
