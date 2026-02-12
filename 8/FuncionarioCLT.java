public class FuncionarioCLT extends Funcionario {

    private double salarioBase;
    private double beneficios;

    public FuncionarioCLT(String nome, double salarioBase, double beneficios) {
        super(nome);
        this.salarioBase = salarioBase;
        this.beneficios = beneficios;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + beneficios;
    }
}
