public class produtoPrincipal {
    static void main(String[] args) {
        produto Produto = new produto("Fone", 1500.00);

        System.out.println("Nome do produto: " + Produto.getNome());
        System.out.println("Preço do produto: " + Produto.getPreço());

        Produto.aplicarDesconto(10);
        System.out.println("Preço do produto após desconto: " + Produto.getPreço());

    }
}
