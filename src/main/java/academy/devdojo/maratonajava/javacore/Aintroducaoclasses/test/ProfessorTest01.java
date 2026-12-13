package academy.devdojo.maratonajava.javacore.Aintroducaoclasses.test;

import academy.devdojo.maratonajava.javacore.Aintroducaoclasses.dominio.Professor;

public class ProfessorTest01 {
    static void main() {
        Professor professor = new Professor();
        professor.nome = "Luiz";
        professor.idadde = 52;
        professor.sexo = 'M';

        System.out.println(professor.nome + " " + professor.idadde + " " + professor.sexo);
    }
}
