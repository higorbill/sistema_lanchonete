import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner leitura = new Scanner(System.in);
        Carrinho meuCarrinho = new Carrinho();
        Cardapio menu = new Cardapio(); // O cardápio já nasce com os itens
        
        int opcao = -1;

        while (opcao != 0) {
            menu.exibirOpcoes();
            System.out.println("0 - Finalizar e Pagar");
            System.out.print("Digite o código do que deseja: ");
            
            opcao = leitura.nextInt();

            if (opcao != 0) {
                Item itemEncontrado = menu.buscarItem(opcao);
                
                if (itemEncontrado != null) {
                    meuCarrinho.adicionarItem(itemEncontrado);
                } else {
                    System.out.println("⚠️ Código inválido! Tente novamente.");
                }
            }
        }

        System.out.println("\n--- RESUMO DO PEDIDO ---");
        meuCarrinho.calcularPreco();
        System.out.println("Obrigado e volte sempre!");
        
        leitura.close();
    }
}
