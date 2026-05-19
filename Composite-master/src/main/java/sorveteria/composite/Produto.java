package sorveteria.composite;

public class Produto extends Item {

    private double preco;

    public Produto(String descricao, double preco) {
        super(descricao);
        this.preco = preco;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getItem() {
        return "Produto: " + this.getDescricao() + " - preço: " + this.preco + "\n";
    }
}