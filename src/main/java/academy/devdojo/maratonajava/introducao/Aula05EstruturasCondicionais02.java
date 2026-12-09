package academy.devdojo.maratonajava.introducao;

public class Aula05EstruturasCondicionais02 {
    static void main() {
        // ex.: if-elseif-else
        // idade < 15 categoria infantil
        // idade >= 15 && idade < 18 categoria juvenil
        // idade >= 18 categoria adulta

        int idade = 16;
        boolean isCategoriaInfantil = idade < 15;
        boolean isCategoriaJuvenil = idade >= 15 && idade < 18;
        boolean isCategoriaAdulta = idade >= 18;
        String categoria;

        if (isCategoriaInfantil) {
            categoria = "Categoria Infantil";
        } else if (isCategoriaJuvenil) {
            categoria = "Categoria Juvenil";
        } else {
            categoria = "Categoria Adulta";
        }

        System.out.println(categoria);

        // No código acima não foi inicia da String categoria, em escopos locais não pode usar uma variável sem ela ser
        // inicializada antes de tentar executadas, se tirarmos o último else temos um erro de compilação, pois assim
        // temos a possibilidade de não atribuir nada nela. Uma solução para esse problema:
        // String categoria = "";
        // inicializamos ela com nada... assim não temos erro de compilação e apenas sobrescrevemos o "" na nossa String
    }
}
