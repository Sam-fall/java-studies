package academy.devdojo.maratonajava.javacore.Bintroducaoclasses.test;

import academy.devdojo.maratonajava.javacore.Bintroducaoclasses.dominio.Estudante;
import academy.devdojo.maratonajava.javacore.Bintroducaoclasses.dominio.ImpressoraEstudante;

public class EstudanteTest01 {
    static void main() {
        Estudante estudante01 = new Estudante();
        Estudante estudante02 = new Estudante();
        ImpressoraEstudante impressora = new ImpressoraEstudante();

        estudante01.nome = "Caio";
        estudante01.idade = 20;
        estudante01.sexo = 'M';

        estudante02.nome = "Alex";
        estudante02.idade = 30;
        estudante02.sexo = 'M';

        System.out.println(estudante01.nome);
        System.out.println(estudante01.idade);
        System.out.println(estudante01.sexo);

        System.out.println("===============================");
        impressora.imprime(estudante01);

        System.out.println("===============================");
        System.out.println(estudante02.nome);
        System.out.println(estudante02.idade);
        System.out.println(estudante02.sexo);

        System.out.println("===============================");
        //passagem de parâmetros por referência quando usado objeto, as alterações são feitas na variavel original e não em uma copia
        estudante01.imprime();

        System.out.println("===============================");
        estudante02.imprime();



    }
}
