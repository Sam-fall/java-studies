package academy.devdojo.maratonajava.introducao;

/**
 *  Pratica
 *  Crie variáveis para os campos descritos abaixo entre <> e imprima a seguinte mensagem:
 *  <br>
 *  Eu <\nome>, moro no endereço <\endereço> , confirmo que recebi o salário de <\salario>, na data <\data>
 *
 * */

public class Aula03TiposPrimitivosExercicio {
    static void main() {
        String nome = "Samuel Meneses";
        String endereco = "Rua do João";
        double salario = 2500.0;
        byte dia = 2;
        byte mes = 12;
        short ano = 2026;

        String comprovanteDePagamento = "Eu " + nome + ", morado no endereço " + endereco + ", confirmo que recebi o salário de " + salario + ", na data " + dia + "/" + mes + "/" + ano;

        System.out.println(comprovanteDePagamento);

    }
}
