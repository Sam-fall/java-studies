package academy.devdojo.maratonajava.introducao;

public class Aula08ArraysMultidimensionais02 {
    static void main() {
        int[][] arrayInt = new int[3][];

        arrayInt[0] = new int[2];
        arrayInt[1] = new int[3];
        arrayInt[2] = new int[1];

        arrayInt[0][0] = 0;
        arrayInt[0][1] = 1;
        arrayInt[1][0] = 10;
        arrayInt[1][1] = 11;
        arrayInt[1][2] = 12;
        arrayInt[2][0] = 20;

        for(int[] arrayBase: arrayInt){
            for(int num : arrayBase){
                System.out.println(num);
            }
        }
    }
}
