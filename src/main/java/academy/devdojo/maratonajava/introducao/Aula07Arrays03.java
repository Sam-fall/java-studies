package academy.devdojo.maratonajava.introducao;

public class Aula07Arrays03 {
    static void main() {
        int[] numeros = new int[3];
        int[] numero2 = {1, 2, 3, 4, 5};


        System.out.println("Print for\n");
        for (int i = 0; i < numero2.length; i++) {
            System.out.println(numero2[i]);
        }

        System.out.println("\nPrint foreach");
        for (int numero : numero2) {
            System.out.println(numero);
        }
    }

}
