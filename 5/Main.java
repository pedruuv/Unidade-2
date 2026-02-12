import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        ProdutoAlimenticio leite = new ProdutoAlimenticio(
                "Leite",
                5.50,
                LocalDate.of(2026, 2, 1)
        );

        leite.exibirInformacoes();
        System.out.println("Data de validade: " + leite.getDataValidade());

        if (leite.estaVencido()) {
            System.out.println("O produto está vencido.");
        } else {
            System.out.println("O produto está dentro do prazo de validade.");
        }
    }
}
