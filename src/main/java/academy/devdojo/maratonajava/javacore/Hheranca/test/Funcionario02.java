package academy.devdojo.maratonajava.javacore.Hheranca.test;

import academy.devdojo.maratonajava.javacore.Hheranca.dominio.Pessoa;

public class Funcionario02 extends Pessoa {

    public Funcionario02(String nome){
        super(nome);
    }

    public void imprime() {
        // nome possui o modificador de acesso "protected". Atributos com modificadores de acesso
        // "protected" pode ser acessado como um "public" pelas classes ques estão no mesmo package
        // ou por classes filhas (subclasse/classe derivada)
        this.nome = "Rafael";
    }
}
