package academy.devdojo.maratonajava.introducao;

public class Aula06EstruturaDeRepeticao03 {
    static void main() {
        //imprima os primeiros 25 numeros de um dado valor. Valor maximo 50
        int valorMax = 50;
        for (int i = 0; i <= valorMax; i++) {
            if (i > 25) {
                break;
            }

            System.out.println(i);
        }
    }

}
