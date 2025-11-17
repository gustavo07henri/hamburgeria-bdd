package steps;

import io.cucumber.java.pt.*;
import peppa.hamburgeria.CardapioService;
import peppa.hamburgeria.PedidoService;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class PedidoSteps {
    private CardapioService cardapio;
    private PedidoService pedido;

    private String item;
    private int quantidade;
    private double desconto;

    private  double resultado;
    private int tempo;
    private String mensagemError;


    @Dado("que o cardápio contém os itens:")
    public void que_o_cardapio_contem_os_itens(io.cucumber.datatable.DataTable datatable){
        cardapio = new CardapioService();
        pedido = new PedidoService(cardapio);

        for(Map<String, String> linha : datatable.asMaps()){
            cardapio.cadastrarItem(
                    linha.get("item"),
                    Double.parseDouble(linha.get("preco"))
            );
        }

    }

    @Dado("que o cliente faz o pedido de {string}")
    public void que_o_cliente_faz_o_pedido_de(String item) {
        this.item = item;
    }

    @E("quantidade igual a {int}")
    public void quantidade_igual(int quantidade){
        this.quantidade = quantidade;
    }

    @E("desconto igual a {double}")
    public void desconto_igual(double desconto){
        this.desconto = desconto;
    }

    @Então("o sistema deve retornar o valor total {double}")
    public void deve_retornar_valor(double esperado){
        try{
            resultado = pedido.calcularTotal(item, quantidade);
            assertEquals(esperado, resultado);
        }catch (Exception e){
            mensagemError = e.getMessage();
            fail("Erro inesperado " + mensagemError);
        }
    }

    @Então("o sistema deve retornar um IllegalArgumentException com mensagem {string}")
    public void deve_retorna_excecao(String esperado){
        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
           pedido.calcularTotal(item, quantidade);
        });
        assertEquals(esperado, ex.getMessage());
    }

    @Então("o sistema deve retornar {double}")
    public void o_sistema_deve_retornar(double esperado){
        try{
            resultado = pedido.calcularDesconto(desconto, item, quantidade);
            assertEquals(esperado, resultado);
        }catch (Exception e){
            mensagemError = e.getMessage();
            fail("Erro inesperado " + mensagemError);
        }
    }

    @Então("o sistema de retorna tempo estimado igual a {int}")
    public void tempo_esperado(int esperado){
        try {
            resultado = pedido.calcularTempoEstimado(quantidade);
            assertEquals(esperado, (int) resultado);
        }catch (Exception e){
            mensagemError = e.getMessage();
            fail("Erro inesperado " + mensagemError);
        }
    }
}
