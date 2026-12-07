package revisao.main;

public class ProdutoTest {
    public static void main(String[] args) {
        double valorDesconto = 50.0;
        Produto produto = new Produto();

        produto.setNome("Teclado Mecânico");
        produto.setPreco(350.0);

        produto.aplicarDesconto(produto, valorDesconto);

        System.out.println(produto.getPreco() + ", " + valorDesconto);
        System.out.println(produto.somarTaxas("Frete e Seguro", 15.5, 20.0, 4.5));
    }
}
