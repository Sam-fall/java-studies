package academy.devdojo.maratonajava.introducao;

public class Aula05EstruturasCondicionais06 {
    static void main() {
        byte dia = 7;
        // valores que o switch aceita: char, int, byte, short, enum,
        // Ex: de switch-case sem break em alguns case
        switch (dia) {
            case 1:
            case 7:
                System.out.println("fim de semana");
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                System.out.println("dia útil");
                break;
            default: // Opção para cada nenhum case corresponda ao valor de entrada do switch
                System.out.println("Opção inválida");
        }
    }
}
