package academy.devdojo.maratonajava.introducao;

public class Aula07Arrays02 {
    static void main() {
        /*
        Arrya sempre sera um objeto
        inicialização de variáveis
        byte, short, int, long, float, double inicia com 0.
        char '\u0000' = ' '
        boolean false
        String null
        */

        String[] nomes = new String[3];
        nomes[0] = "Samuel";
        nomes[1] = "Vitória";
        nomes[2] = "Celine";

        for (int i = 0; i < nomes.length; i++) {
            System.out.println(nomes[i]);
        }


    }
}
