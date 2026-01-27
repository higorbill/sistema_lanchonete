import java.util.ArrayList;

public class Cardapio {
    private ArrayList<Item> listaProdutos;

    public Cardapio() {
        this.listaProdutos = new ArrayList<>();
        
        listaProdutos.add(new Item("Filé com Fritas", 50.00, 1));
        listaProdutos.add(new Item("Asinha de Frango", 35.00, 2));
        listaProdutos.add(new Item("Coca-Cola", 5.99, 3));
        listaProdutos.add(new Item("Suco de Laranja", 10.00, 4));
    }

    
    public void exibirOpcoes() {
        System.out.println("\n--- CARDÁPIO DO DIA ---");
        for (Item i : listaProdutos) {
            System.out.println(i.getCodigo() + " - " + i.getNome() + " (R$ " + i.getPreco() + ")");
        }
    }

    // O "pulo do gato": busca um item pelo código
    public Item buscarItem(int codigo) {
        for (Item i : listaProdutos) {
            if (i.getCodigo() == codigo) {
                return i; 
            }
        }
        return null; 
    }
}