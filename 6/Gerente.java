public class Gerente extends Funcionario {

    private String departamento;

    public Gerente(String nome, double salario, String departamento) {
        super(nome, salario); // chama o construtor da superclasse
        this.departamento = departamento;
    }

    public void exibirDadosGerente() {
        exibirDados(); // método herdado
        System.out.println("Departamento: " + departamento);
    }
}
