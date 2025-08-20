package funcionarios;

public class Funcionario {
    private String nome;       
    int idade;                 
    protected String setor;    
    public double salario;     

    public Funcionario(String nome, int idade, String setor, double salario) {
        this.nome = nome;
        this.idade = idade;
        this.setor = setor;
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }
}
