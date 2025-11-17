package peppa.hamburgeria;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        CardapioService cardapioService = new CardapioService();
        PedidoService pedidoService = new PedidoService(cardapioService);

        cardapioService.cadastrarItem("bata frita", 12);
        cardapioService.cadastrarItem("x-salada", 22);
        cardapioService.cadastrarItem("x-bacon", 25);

        double desconto = pedidoService.calcularDesconto(10, "bata frita", 2);
        double total = pedidoService.calcularTotal("x-bacon", 1);
        int tempo = pedidoService.calcularTempoEstimado(5);
        System.out.println(tempo);
        System.out.println(desconto);
        System.out.println(total);
    }
}

