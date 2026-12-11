package academy.devdojo.maratonajava.introducao;

public class Aula06EstruturaDeRepeticao02 {
    static void main() {
        // imprima todos os numero pares de 0 até 1000000

        for(int count = 1; count < 1000000; ++count){
            if(count % 2 == 0){
                System.out.println(count);
            }

        }
    }
}
