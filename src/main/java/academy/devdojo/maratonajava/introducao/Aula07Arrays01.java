package academy.devdojo.maratonajava.introducao;

public class Aula07Arrays01 {
    static void main() {
        int idade01 = 15;
        int idade02 = 20;
        int idade03 = 21;

        int[] idade = new int[3];
        idade[0] = 10;
        idade[1] = 20;
        idade[2] = 30;

        for (int i = 0; i < 3; i++) {
            System.out.println(idade[i]);
        }

    }
}
