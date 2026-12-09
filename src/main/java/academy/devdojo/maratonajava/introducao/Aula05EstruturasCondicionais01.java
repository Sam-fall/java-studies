package academy.devdojo.maratonajava.introducao;

public class Aula05EstruturasCondicionais01 {
    static void main() {
        int idade = 20;

        // if-else
        // if(true) System.out.println("Dentro do if"); é possível executar uma unica instrução no if sem fazer uso de "{ }"
        if (true) { // O valor dentro do if deve ser obrigatoriamente um resultado do tipo boolean
            System.out.println("Dentro do if");
        }

        System.out.println("Fora do if");

        if(idade >= 18){
            System.out.println("Maior de idade");
        }else { // não pode ter um else sem um if
            System.out.println("Menor de idade");
        }

        // outra forma de fazer o mesmo, no formato "clean code", este segunda forma tem o mesmo desempenho, mas traz uma
        // abordagem melhor, principalmente caso as regras de negócios cresça, ou seja, reutilizadas em outra parte do código

        boolean isMaiorIdade = idade >= 18;
        if(isMaiorIdade){
            System.out.println("Maior de idade");
        }else {
            System.out.println("Menor de idade");
        }
    }
}
