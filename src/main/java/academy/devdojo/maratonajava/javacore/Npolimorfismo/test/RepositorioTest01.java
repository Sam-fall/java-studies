package academy.devdojo.maratonajava.javacore.Npolimorfismo.test;

import academy.devdojo.maratonajava.javacore.Npolimorfismo.repositorio.Repositorio;
import academy.devdojo.maratonajava.javacore.Npolimorfismo.servico.RepositorioArquivo;
import academy.devdojo.maratonajava.javacore.Npolimorfismo.servico.RepositorioBancoDeDados;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class RepositorioTest01 {
    static void main() {
        //RepositorioBancoDeDados repositorioBancoDeDados = new RepositorioBancoDeDados();
        //repositorioBancoDeDados.salvar();

        Repositorio repositorio = new RepositorioArquivo();
        Repositorio repositorio2 = new RepositorioBancoDeDados();

        repositorio.salvar();
        repositorio2.salvar();

        // Assim como foi com o tipo "Repositorio" no javacore temos o polimorfismo, por exemplo, a ‘interface’ List
        List<String> list = new LinkedList<String>();
        list.add("Gabriel");
        list.add("Rafael");
        list.add("Matheus");
        list.add("Lucas");

        List<String> list2 = new ArrayList<String>();
        list2.add("Isaac");
        list2.add("Kaio");
        list2.add("Miguel");
        list2.add("Daniel");

        System.out.println(list);
        System.out.println(list2);




    }
}
