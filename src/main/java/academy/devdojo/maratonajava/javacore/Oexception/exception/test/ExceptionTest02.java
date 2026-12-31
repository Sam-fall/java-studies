package academy.devdojo.maratonajava.javacore.Oexception.exception.test;

import java.io.File;
import java.io.IOException;

public class ExceptionTest02 {

    static void main() throws IOException{
        // Em metodos privados se usa try and catch e publico throws... mas depender muito da aplicação do metodo
        criarNovoArquivo();

    }

    private static void criarNovoArquivo() throws IOException{
        File file = new File("arquivo1\\test.txt");
        try {
            boolean criado = file.createNewFile();
            System.out.println("Arquivo criado: " + criado);
        } catch (IOException e) {
            e.printStackTrace();
             throw e;
        }

    }
}
