import java.time.LocalDate;

public class ProdutoAlimenticio extends Produto {

    private LocalDate dataValidade;

    public ProdutoAlimenticio(String nome, double preco, LocalDate dataValidade) {
        super(nome, preco);
        this.dataValidade = dataValidade;
    }

    public LocalDate getDataValidade() {
        return dataValidade;
    }

    public boolean estaVencido() {
        return LocalDate.now().isAfter(dataValidade);
    }
}
