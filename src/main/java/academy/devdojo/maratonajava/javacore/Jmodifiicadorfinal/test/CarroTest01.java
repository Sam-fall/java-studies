package academy.devdojo.maratonajava.javacore.Jmodifiicadorfinal.test;

import academy.devdojo.maratonajava.javacore.Jmodifiicadorfinal.dominio.Carro;
import academy.devdojo.maratonajava.javacore.Jmodifiicadorfinal.dominio.Comprador;
import academy.devdojo.maratonajava.javacore.Jmodifiicadorfinal.dominio.Subaru;

public class CarroTest01 {
    static void main() {
        Carro carro = new Carro();
        Comprador comprador02 = new Comprador();

        System.out.println(carro.COMPRADOR);

        carro.COMPRADOR.setNome("João");
        System.out.println(carro.COMPRADOR);

        Subaru subaru = new Subaru();
        subaru.setNome("WRX STI");

        subaru.imprime();

        System.out.println(subaru.COMPRADOR.getNome());

    }
}
