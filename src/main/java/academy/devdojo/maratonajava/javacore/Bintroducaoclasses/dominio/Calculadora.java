package academy.devdojo.maratonajava.javacore.Bintroducaoclasses.dominio;

public class Calculadora {

    public void somaDoisNumero() {
        System.out.println(10 + 10);
    }

    public void subtraiDoisNumeros() {
        System.out.println(21 - 2);
    }

    public void multiplicaDoisNumeros(int num01, float num02) {
        System.out.println(num01 * num02);
    }

    public double divideDoisNumeros(double num01, double num02) {
        if (num02 == 0) {
            return 0;
        }
        return num01 / num02;
    }

    public double divideDoisNumeros02(double num01, double num02) {
        if (num02 == 0) {
            return 0;
        } else {
            return num01 / num02;
        }
    }

    public void imprimeDivisaoDeDoisNumeros(double num01, double num02) {
        if (num02 == 0) {
            System.out.println("não existe divisão por zero");
            return;
        } else {
            System.out.println(num01 / num02);
        }
    }

    public void alteraDoisNumeros(int num01, int num02) {
        num01 = 99;
        num02 = 22;
        System.out.println("Dentro do alteraDoisNumeros");
        System.out.println("Num01 " + num01);
        System.out.println("Num02 " + num02);
    }

    public void somaArray(int[] numeros) {
        int soma = 0;
        for (int num : numeros) {
            soma += num;
        }

        System.out.println(soma);
    }

    //VarArgs é uma forma de pegar um número indefinido de parâmetros (do mesmo tipo) e transforma em um vetor
    public void somaVarArgs(int num01, int num02, int... numeros) {
        int soma = num01 + num02;
        for (int num : numeros) {
            soma += num;
        }

        System.out.println(soma);
    }
}
