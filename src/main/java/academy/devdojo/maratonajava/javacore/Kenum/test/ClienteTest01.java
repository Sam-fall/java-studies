package academy.devdojo.maratonajava.javacore.Kenum.test;

import academy.devdojo.maratonajava.javacore.Kenum.dominio.Cliente;
import academy.devdojo.maratonajava.javacore.Kenum.dominio.TipoCliente;
import academy.devdojo.maratonajava.javacore.Kenum.dominio.TipoPagamento;

public class ClienteTest01 {
    static void main() {
        Cliente client1 = new Cliente("Farael", TipoCliente.PESSOA_FISICA, TipoPagamento.CREDITO);
        Cliente client2 = new Cliente("Douglas", TipoCliente.PESSOA_JURIDICA, TipoPagamento.DEBITO);
        Cliente client3 = new Cliente("Gabriel", TipoCliente.PESSOA_FISICA, TipoPagamento.PIX);
        Cliente client4 = new Cliente("Felipe", TipoCliente.PESSOA_JURIDICA, TipoPagamento.DINHEIRO);

        System.out.println(client1);
        System.out.println(client2);
        System.out.println(client3);
        System.out.println(client4);

        System.out.println("Desconta em Debito para R$100 é de " + TipoPagamento.DEBITO.calcularDesconto(100));

        TipoCliente tipoCliente = TipoCliente.valueOf("PESSOA_FISICA");
        System.out.println(tipoCliente);

        TipoCliente tipoCliente2 = TipoCliente.tipoClientePorNomeRelatorio("Pessoa Física");
        System.out.println(tipoCliente2);

        TipoCliente tipoCliente3 = TipoCliente.tipoClientePorNomeRelatorio("Pessoa Jurídica");
        System.out.println(tipoCliente3);

        TipoCliente tipoCliente4 = TipoCliente.tipoClientePorNomeRelatorio("PessoaJurídica");
        System.out.println(tipoCliente4);


    }
}
