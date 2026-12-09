package academy.devdojo.maratonajava.introducao;

public class Aula05EstruturasCondicionais05 {
    static void main() {
        // Switch-Case
        // Imprima o dia da semana, considerando 1 como domingo
        byte dia = 5;
        // valores que o switch aceita: char, int, byte, short, enum, String
        switch (dia) {
            case 1:
                System.out.println("Domingo");
                // se não colocar o breack ele vai executar todos os cases (incluindo o default) que estiver em sequência,
                // mesmo depois de já ter achado o case certo com o breack após entra no case e executar o conteúdo ele
                // sai do switch-case
                break;
            case 2:
                System.out.println("Segunda-feira");
                break;
            case 3:
                System.out.println("Terça-feira");
                break;
            case 4:
                System.out.println("Quarta-feira");
                break;
            case 5:
                System.out.println("Quinta-feira");
                break;
            case 6:
                System.out.println("Sexta-feira");
                break;
            case 7:
                System.out.println("Sábado");
                break;
            default: // Opção para cada nenhum case corresponda ao valor de entrada do switch
                System.out.println("Opção inválida");
        }

        // outro exemplo de switch-case

        char sexo = 'M';

        switch (sexo){
            case 'F':
                System.out.println("Sexo: Feminino");
                break;
            case 'M':
                System.out.println("Sexo: Masculino");
                break;
            default:
                System.out.println("Opção inválida");
        }

    }
}
