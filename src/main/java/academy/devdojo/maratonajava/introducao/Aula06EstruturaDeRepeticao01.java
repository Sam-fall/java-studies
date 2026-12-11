package academy.devdojo.maratonajava.introducao;

public class Aula06EstruturaDeRepeticao01 {
    static void main() {
        // while, do while, for

        int count = 0;
        while (count < 10) {
            System.out.println(count);
            count ++;
        }

        System.out.println("do-while\n");


        // do-while ele executa e depois verifica, se for true ele executa novamente
        do {
            System.out.println(count);
            count ++;
        } while (count < 10);

        System.out.println("\n\nfor\n");

        for (count = 0; count < 10; count++){
            System.out.println(count);
        }
    }
}
