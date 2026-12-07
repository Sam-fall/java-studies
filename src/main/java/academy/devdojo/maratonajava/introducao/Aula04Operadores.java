package academy.devdojo.maratonajava.introducao;

public class Aula04Operadores {
    static void main() {
        // Operadores aritméticos básicos: + - / *
        int numero01 = 10;
        int numero02 = 20;

        double resultado01 = numero01 / numero02; // resultado = 0, a divisão de números inteiros resulta num número inteiro
        double resultado02 = numero01 / (double) numero02; // resultado = 0.5, (double) 10 / (double) 20 = 0.5

        System.out.println("Divisão inteira (resultado01): " + resultado01);
        System.out.println("Divisão com cast (resultado02): " + resultado02);
        System.out.println("Subtração (20 - 10): " + (numero02 - numero01));

        System.out.println("Soma (1+1+1+1): " + (1 + 1 + 1 + 1));
        System.out.println("Texto literal: " + "1+1+1+1");
        System.out.println("Soma + concatenação (1+1+\"1\"+1): " + (1 + 1 + "1" + 1));

        // % (resto da divisão)
        int resto = 20 % 2;
        System.out.println("Resto da divisão (20 % 2): " + resto);

        System.out.println();

        // Operadores relacionais (ou de comparação): >, >=, <, <=, ==, != (sempre retornam boolean)
        boolean isDezMaiorQueVinte = 10 > 20;
        boolean isDezMenorQueVinte = 10 < 20;
        boolean isDezIgualVinte = 10 == 20;
        boolean isDezIgualDez = 10 == 10;
        boolean isDezDiferenteDez = 10 != 10;

        System.out.println("10 > 20: " + isDezMaiorQueVinte);
        System.out.println("10 < 20: " + isDezMenorQueVinte);
        System.out.println("10 == 20: " + isDezIgualVinte);
        System.out.println("10 == 10: " + isDezIgualDez);
        System.out.println("10 != 10: " + isDezDiferenteDez);

        System.out.println();

        // Operadores lógicos: && (AND), || (OR), ! (NOT), ^ (XOR), & (AND Simples), | (OR Simples)
        boolean isBaixaUmidade = true;
        boolean isNuvensEscuras = false;
        boolean isVentando = true;
        boolean isFazerSol = isBaixaUmidade && !isNuvensEscuras && isVentando;

        System.out.println("Vai fazer sol? " + isFazerSol);

        double saldoContaCorrente = 200;
        double saldoContaPoupanca = 10000;
        float valorTecladoRoland = 5000F;
        boolean isTecladoRolandCompravel = saldoContaCorrente > valorTecladoRoland || saldoContaPoupanca > valorTecladoRoland;

        System.out.println("Podemos comprar o teclado da Roland? " + isTecladoRolandCompravel);

        System.out.println();

        // Operadores de atribuição: =, +=, -=, *=, /=, %=
        double bonus = 1800;
        bonus += 1000; // bonus = bonus + 1000
        bonus -= 1000; // bonus = bonus - 1000
        bonus *= 2;
        bonus /= 2;
        bonus %= 2;

        System.out.println("Valor final do bônus: " + bonus);

        System.out.println();

        // Operadores de incremento e decremento: ++, --
        int contador = 0;
        contador += 1;
        contador++; // contador += 1

        // <variavel>++ realiza a soma depois de executar
        System.out.println("Pós-incremento (contador++): " + contador++);
        // ++<variavel> realiza a soma antes de executar
        System.out.println("Pré-incremento (++contador): " + ++contador);

        // O mesmo vale para o --
        System.out.println("Pós-decremento (contador--): " + contador--);
        System.out.println("Pré-decremento (--contador): " + --contador);
    }
}