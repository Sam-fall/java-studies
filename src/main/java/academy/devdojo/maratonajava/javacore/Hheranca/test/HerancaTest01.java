package academy.devdojo.maratonajava.javacore.Hheranca.test;

import academy.devdojo.maratonajava.javacore.Hheranca.dominio.Endereco;
import academy.devdojo.maratonajava.javacore.Hheranca.dominio.Funcionario;
import academy.devdojo.maratonajava.javacore.Hheranca.dominio.Pessoa;

public class HerancaTest01 {
    static void main() {
        Endereco endereco = new Endereco();
        endereco.setRua("Av. Ana Costa");
        endereco.setCep("11060-000");

        Pessoa pessoa = new Pessoa("Douglas");
        pessoa.setCpf("123456789-00");
        pessoa.setEndereco(endereco);

        pessoa.imprime();

        Funcionario funcionario = new Funcionario("Felipe", "98765431-00");
        funcionario.setEndereco(endereco);
        funcionario.setSalario(3050.60);
        funcionario.imprime();


    }
}
