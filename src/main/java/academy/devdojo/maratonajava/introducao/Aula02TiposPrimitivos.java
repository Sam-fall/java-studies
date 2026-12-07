package academy.devdojo.maratonajava.introducao;

public class Aula02TiposPrimitivos {
    static void main(String[] args) {
        //int, double, float, char, byte, short, long, boolean
        //Convenções de código: nome das variáveis em camelCase e se possível em inglês
        int idadeDoPaiNaHoraDoCadastro = 45;
        double salarioDouble = 2000.0;
        float salarioFloat = 2500.0f; //2500 é um int, 2500.0 é um double e 2500.0f é um float
        byte idadeByte = 40;
        short idadeShort = 30;
        boolean verdadeiro = true;
        boolean falso = false; // não pode colocar 1 ou 0, tem que atribuir false ou true
        char caractere = 'S';

        //String não é tipo primitivo
        String texto = "String não é um vetor de caractere e sim um objeto imutável que representa uma sequência de caracteres";

        System.out.println(texto);

        System.out.println("Variável tipo int idadeDoPaiNaHoraDoCadastro = " + idadeDoPaiNaHoraDoCadastro);
        System.out.println(false);
        System.out.println(caractere);

        caractere = 65; //ASCII na tabela
        System.out.println(caractere);

        caractere = '\u004D'; //Unicode (o valor é coordenada x + y em hex
        System.out.println(caractere);

        //uso de cast
        idadeByte = (byte)idadeShort;
        System.out.println(idadeByte);


    }

}
