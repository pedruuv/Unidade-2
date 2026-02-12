import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(new FuncionarioCLT("Ana", 3000.0, 800.0));
        funcionarios.add(new FuncionarioPJ("Carlos", 100.0, 160));
        funcionarios.add(new FuncionarioCLT("Marina", 4500.0, 1200.0));

        for (Funcionario f : funcionarios) {
            System.out.println("Funcionário: " + f.getNome());
            System.out.println("Salário: R$ " + f.calcularSalario());
            System.out.println("----------------------");
        }
    }
}
