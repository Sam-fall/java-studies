package academy.devdojo.maratonajava.javacore.Gassociacao.test;

import academy.devdojo.maratonajava.javacore.Gassociacao.dominio.Escola;
import academy.devdojo.maratonajava.javacore.Gassociacao.dominio.Professor;

public class EscolaTest01 {
    static void main() {
        Escola escola01 = new Escola("E. M. Alfredo");
        Professor professor01 = new Professor("Prof_a Maria");
        Professor professor02 = new Professor("Prof_o José");
        Professor professor03 = new Professor("Prof_o Marcos");

        Professor[] professores = {professor01, professor02, professor03};

        Escola escola02 = new Escola("E. M. Sebastião", professores);

        System.out.println("Escola01");
        escola01.imprime();
        System.out.println("====================================");
        System.out.println("Escola02");
        escola02.imprime();


    }
}
