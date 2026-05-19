package sorveteria.composite;

import java.util.ArrayList;
import java.util.List;

public class Categoria extends Item {

    private List<Item> itens;

    public Categoria(String descricao) {
        super(descricao);
        this.itens = new ArrayList<Item>();
    }

    public void addItem(Item item) {
        this.itens.add(item);
    }

    public String getItem() {
        String saida = "";
        saida = "Categoria: " + this.getDescricao() + "\n";
        for (Item item : itens) {
            saida += item.getItem();
        }
        return saida;
    }
}