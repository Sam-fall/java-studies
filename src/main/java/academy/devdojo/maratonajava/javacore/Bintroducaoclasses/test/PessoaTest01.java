package academy.devdojo.maratonajava.javacore.Bintroducaoclasses.test;

import academy.devdojo.maratonajava.javacore.Bintroducaoclasses.dominio.Pessoa;

public class PessoaTest01 {
    static void main() {
        Pessoa pessoa01 = new Pessoa();

        pessoa01.setNome("Ronaldo");
        pessoa01.setIdade(45);

        pessoa01.imprime();

        // A variável de referência (pessoao01) fora do objeto não tem acesso aos atributos e métodos que não são 'public'
        System.out.println("Nome: " + pessoa01.getNome());
        System.out.println("Idade: " + pessoa01.getIdade());
    }
}
