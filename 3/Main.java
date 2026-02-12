public class Main {
    public static void main(String[] args) {

        Produto produto = new Produto("Notebook", 3500.00, 10);

        produto.setPreco(3200.00);
        produto.setQuantidadeEstoque(15);

        System.out.println("Produto: " + produto.getNome());
        System.out.println("Preço: " + produto.getPreco());
        System.out.println("Estoque: " + produto.getQuantidadeEstoque());
    }
}
