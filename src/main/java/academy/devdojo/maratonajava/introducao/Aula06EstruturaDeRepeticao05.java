package academy.devdojo.maratonajava.introducao;

public class Aula06EstruturaDeRepeticao05 {
    static void main() {
        // dado o valor de um carro, descubra em quantas vezes ele pode ser parcelas
        // condição valorParcela >= 1000

        double valorTotal = 30000;
        for (int parcela = 1; parcela <= valorTotal; parcela++) {
            double valorParcela = valorTotal / parcela;
            if (valorParcela < 1000){
                continue;
            }
            System.out.println("Parcela " + parcela + " R$ " + valorParcela);


        }
    }
}
