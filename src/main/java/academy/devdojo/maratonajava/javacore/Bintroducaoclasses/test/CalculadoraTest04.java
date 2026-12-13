package academy.devdojo.maratonajava.javacore.Bintroducaoclasses.test;

import academy.devdojo.maratonajava.javacore.Bintroducaoclasses.dominio.Calculadora;

public class CalculadoraTest04 {
    static void main() {
        Calculadora calculadora = new Calculadora();
        int num01 = 1;
        int num02 = 2;

        calculadora.alteraDoisNumeros(num01, num02); //tipos primitivos fazem passagem por valor e não por referencia

        System.out.println("Dentro CalculadoraTest04");
        System.out.println("Num01 " + num01);
        System.out.println("Num02 " + num02);

    }
}
