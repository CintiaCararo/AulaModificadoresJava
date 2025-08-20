package empresa;

import funcionarios.Funcionario;

public class Gerente extends Funcionario {

    public Gerente(String nome, int idade, String setor, double salario) {
        super(nome, idade, setor, salario);
    }

    public void mostrarDados() {
        // tente acessar aqui cada atributo herdado
    }
}
