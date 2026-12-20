package academy.devdojo.maratonajava.javacore.Gassociacao.dominio;

public class Professor {
    private String nome;
    private String especialidade;
    private Seminario[] seminarios;

    public Professor(String nome) {
        this.nome = nome;
    }

    public Professor(String nome, String especialidade) {
        this.nome = nome;
        this.especialidade = especialidade;
    }

    public Professor(String nome, String especialidade, Seminario[] seminarios) {
        this.nome = nome;
        this.especialidade = especialidade;
        this.seminarios = seminarios;
    }

    public void imprime(){
        System.out.println("------------------------");
        System.out.println("Professor: " + this.nome);

        if (especialidade != null){
            System.out.println("Especialidade: "+especialidade);
        } else {
            System.out.println("Especialidade não cadastrada");
        }
        if (this.seminarios != null){
            System.out.println("Seminários cadastrados:");
            for (Seminario seminario : seminarios) {
                seminario.imprime();
                if (seminario.getAlunos() != null){
                    for (Aluno aluno : seminario.getAlunos()) {
                        aluno.imprime();
                    }

                }
            }
        } else {
            System.out.println("Nenhum seminário cadastrado");
        }
    }

    public Seminario[] getSeminarios() {
        return seminarios;
    }

    public void setSeminarios(Seminario[] seminarios) {
        this.seminarios = seminarios;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
