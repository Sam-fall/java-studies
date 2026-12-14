package academy.devdojo.maratonajava.javacore.Bintroducaoclasses.test;

import academy.devdojo.maratonajava.javacore.Bintroducaoclasses.dominio.Funcionario;

public class FuncionarioTest01 {
    static void main() {
        Funcionario funcionario = new Funcionario();
        funcionario.setNome("Rodrigo");
        funcionario.setIdade(43);
        funcionario.setSalarios(new double[]{1650.43, 1800.00, 2450.50});
        funcionario.imprimir();
    }
}
