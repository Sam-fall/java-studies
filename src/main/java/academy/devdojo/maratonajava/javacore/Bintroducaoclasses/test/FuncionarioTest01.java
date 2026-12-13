package academy.devdojo.maratonajava.javacore.Bintroducaoclasses.test;

import academy.devdojo.maratonajava.javacore.Bintroducaoclasses.dominio.Funcionario;

public class FuncionarioTest01 {
    static void main() {
        Funcionario funcionario = new Funcionario();
        funcionario.nome = "Rodrigo";
        funcionario.idade = 34;
        funcionario.salarios = new double[]{1650.43, 1000.00, 2450,50};
        funcionario.imprimir();
    }
}
