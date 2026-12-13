package academy.devdojo.maratonajava.javacore.Bintroducaoclasses.test;

import academy.devdojo.maratonajava.javacore.Bintroducaoclasses.dominio.Calculadora;

public class CalculadoraTest03 {
    static void main() {
        Calculadora calculadora = new Calculadora();

        double resultado = calculadora.divideDoisNumeros(32.3, 54.5);
        System.out.println(resultado);
        System.out.println(calculadora.divideDoisNumeros(32.3, 54.5));
        calculadora.imprimeDivisaoDeDoisNumeros(84, 24);
    }
}
