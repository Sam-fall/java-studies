package academy.devdojo.maratonajava.introducao;

public class Aula06EstruturaDeRepeticao04 {
    static void main() {
        // dado o valor de um carro, descubra em quantas vezes ele pode ser parcelas
        // condição valorParcela >= 1000

        double valorTotal = 30000;
        for (int parcela = 1; parcela <= valorTotal; parcela++) {
            double valorParcela = valorTotal / parcela;
            if (valorParcela >= 1000) {
                System.out.println("Parcela " + parcela + " R$ " + valorParcela);
            }else {
                break;
            }
            System.out.println("fora do if, mas dentro do for");

            /*
            outra opção:

            double valorParcela = valorTotal / parcela;
            if (valorParcela < 1000){
                break;
            }
            System.out.println("Parcela " + parcela + " R$ " + valorParcela);
            System.out.println("fora do if, mas dentro do for");




            */

        }
    }
}
