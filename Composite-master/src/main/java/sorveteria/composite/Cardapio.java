package sorveteria.composite;

public class Cardapio {

    private Item item;

    public void setItem(Item item) {
        this.item = item;
    }

    public String getCardapio() {
        if (this.item == null) {
            throw new NullPointerException("Cardápio sem itens");
        }
        return this.item.getItem();
    }
}