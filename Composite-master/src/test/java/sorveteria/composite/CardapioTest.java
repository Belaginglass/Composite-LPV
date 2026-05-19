package sorveteria.composite;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CardapioTest {

    @Test
    void deveRetornarItensCardapio() {
        Categoria categoria1 = new Categoria("Sorvetes de Massa");
        Produto produto11 = new Produto("Chocolate", 5.0);
        Produto produto12 = new Produto("Baunilha", 5.0);
        categoria1.addItem(produto11);
        categoria1.addItem(produto12);

        Categoria categoria2 = new Categoria("Picolés");
        Produto produto21 = new Produto("Morango", 2.0);
        Produto produto22 = new Produto("Limão", 2.0);
        categoria2.addItem(produto21);
        categoria2.addItem(produto22);

        Categoria categoria3 = new Categoria("Coberturas");
        Produto produto31 = new Produto("Calda de Caramelo", 1.0);
        categoria3.addItem(produto31);

        Categoria cardapioCompleto = new Categoria("Cardápio Geral");
        cardapioCompleto.addItem(categoria1);
        cardapioCompleto.addItem(categoria2);
        cardapioCompleto.addItem(categoria3);

        Cardapio cardapio = new Cardapio();
        cardapio.setItem(cardapioCompleto);

        assertEquals("Categoria: Cardápio Geral\n" +
                "Categoria: Sorvetes de Massa\n" +
                "Produto: Chocolate - preço: 5.0\n" +
                "Produto: Baunilha - preço: 5.0\n" +
                "Categoria: Picolés\n" +
                "Produto: Morango - preço: 2.0\n" +
                "Produto: Limão - preço: 2.0\n" +
                "Categoria: Coberturas\n" +
                "Produto: Calda de Caramelo - preço: 1.0\n", cardapio.getCardapio());
    }

    @Test
    void deveRetornarExecacaoCardapioSemItens() {
        try {
            Cardapio cardapio = new Cardapio();
            cardapio.getCardapio();
            fail();
        }
        catch (NullPointerException e) {
            assertEquals("Cardápio sem itens", e.getMessage());
        }
    }
}