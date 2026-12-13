package academy.devdojo.maratonajava.javacore.Bintroducaoclasses.test;

import academy.devdojo.maratonajava.javacore.Bintroducaoclasses.dominio.Calculadora;

public class CalculadoraTest05 {
    static void main() {
        Calculadora calculadora = new Calculadora();
        int[] numeros = {1, 2, 3, 4, 5, 6, 7, 8};
        calculadora.somaArray(numeros);
        calculadora.somaVarArgs(-1, 1, numeros);
        calculadora.somaVarArgs(1, 2, 3, 4, 5, 6, 7, 8);
    }
}
