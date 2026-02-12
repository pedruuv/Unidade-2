public class Engenheiro extends Funcionario {

    private String especialidade;

    public Engenheiro(String nome, double salario, String especialidade) {
        super(nome, salario);
        this.especialidade = especialidade;
    }

    public void projetar() {
        System.out.println(nome + " está projetando como engenheiro de " + especialidade);
    }
}
