package escola;

public class Aluno {
    private String nome;
    int idade;
    protected String curso;
    public String matricula;

    public Aluno(String nome, int idade, String curso, String matricula) {
        this.nome = nome;
        this.idade = idade;
        this.curso = curso;
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }
}

