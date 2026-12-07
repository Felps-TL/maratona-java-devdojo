package revisao.main;

public class Produto {
    private String nome;
    private double preco;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double valor) {
        preco = valor;
    }

    public void aplicarDesconto(Produto p, double desconto) {
        p.preco = p.preco - desconto;
        desconto = 0;
    }

    public double somarTaxas(String descricao, double... taxas) {
        double total = 0.0;
        for (double taxa : taxas) {
            total += taxa;
        }
        System.out.println(descricao);
        return total;
    }
}
