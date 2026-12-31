package academy.devdojo.maratonajava.javacore.Oexception.exception.test;

import java.io.File;
import java.io.IOException;

public class ExceptionTest01 {
    static void main() {
        criarNovoArquivo();
    }

    private static void criarNovoArquivo(){
        File file = new File("arquivo\\test.txt");
        try {
            boolean criado = file.createNewFile();
            System.out.println("Arquivo criado: "+criado);
        }catch (IOException e){
            e.printStackTrace();
        }

    }
}
