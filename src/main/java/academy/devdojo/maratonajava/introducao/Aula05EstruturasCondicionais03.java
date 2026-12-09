package academy.devdojo.maratonajava.introducao;

public class Aula05EstruturasCondicionais03 {
    static void main() {
        // doar se salario > 5000

        double salario = 3000;
        String mensagemDoar = "Eu vou doar 500 pro DevDojo";
        String mensagemNaoDoar = "Ainda não tenho condições, mas vou ter!";

        // (condicao) ? verdadeiro : falso

        // resultado é uma String, então ele deve receber uma String como resultado, o memos vale para os outros tipos
        String resultado = salario > 5000 ? mensagemDoar : mensagemNaoDoar;

        System.out.println(resultado);
        // ou...
        System.out.println(salario > 5000 ? mensagemDoar : mensagemNaoDoar);
    }
}
