package academy.devdojo.maratonajava.javacore.Gassociacao.test;

import academy.devdojo.maratonajava.javacore.Gassociacao.dominio.Aluno;
import academy.devdojo.maratonajava.javacore.Gassociacao.dominio.Local;
import academy.devdojo.maratonajava.javacore.Gassociacao.dominio.Professor;
import academy.devdojo.maratonajava.javacore.Gassociacao.dominio.Seminario;

public class AssociacaoTest {
//    Crie um sistema que gerencie seminarios
//
//    O sitema deverá cadastrar seminários, estudantes, professores e local onde será realizado
//
//    Um aluno poderá estar em apenas um seminário
//    Um seminário poderá ter nenhum ou vários alunos
//    Um professor poderá ministrar vários seminários
//    Um seminário deve ter um local
//
//    Campos básicos (excluindo relacionamento)
//    seminário: título
//    aluno: nome e idade
//    professor: nome, especialidade
//    local: endereço

    static void main() {
        Local local = new Local("Rua das Laranjeiras");
        Aluno aluno = new Aluno("Rafael", 17);
        Professor professor = new Professor("Alexandre", "Redes de computador");
        Aluno[] alunos = {aluno};
        Seminario seminario = new Seminario("segurança em redes de computador", alunos,local);
        aluno.setSeminario(seminario);

        Seminario seminarios[] = {seminario};

        professor.setSeminarios(seminarios);

        professor.imprime();




    }
}
