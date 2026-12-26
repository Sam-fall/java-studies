package academy.devdojo.maratonajava.javacore.Npolimorfismo.test;

import academy.devdojo.maratonajava.javacore.Npolimorfismo.dominio.Computador;
import academy.devdojo.maratonajava.javacore.Npolimorfismo.dominio.Produto;
import academy.devdojo.maratonajava.javacore.Npolimorfismo.dominio.Tomate;
import academy.devdojo.maratonajava.javacore.Npolimorfismo.servico.CalculadoraImposto;

public class ProdutoTest03 {
    static void main() {
        Produto produto = new Computador("Ryzen 9", 4500.0);
        Tomate tomate = new Tomate(" Tomate Ingles", 50.40);
        tomate.setDataValidade("11/01/2027");

        CalculadoraImposto.calcularImposto(produto);
        System.out.println("-------------------------------------");
        CalculadoraImposto.calcularImposto(tomate);

    }
}

