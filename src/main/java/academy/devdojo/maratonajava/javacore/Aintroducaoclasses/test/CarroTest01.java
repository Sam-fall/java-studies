package academy.devdojo.maratonajava.javacore.Aintroducaoclasses.test;

import academy.devdojo.maratonajava.javacore.Aintroducaoclasses.dominio.Carro;

public class CarroTest01 {
    static void main() {
        Carro carro01 = new Carro();
        Carro carro02 = new Carro();

        carro01.nome = "Fusca Bala";
        carro01.modelo = "Sport";
        carro01.ano = 1969;

        carro02.nome = "Mustang";
        carro02.modelo = "GT 500";
        carro02.ano = 1968;

        carro01 = carro02;

        carro02.nome = "Fogão";
        carro01.modelo = "indução_2000";

        System.out.println("Carro01:");
        System.out.println(carro01.nome);
        System.out.println(carro01.modelo);
        System.out.println(carro01.ano);

        System.out.println("\nCarro02:");
        System.out.println(carro02.nome);
        System.out.println(carro02.modelo);
        System.out.println(carro02.ano);
    }
}
