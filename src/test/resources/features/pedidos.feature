# language: pt

@hamburgueria
Funcionalidade: Pedidos na hamburgueria Peppa Lanches
  Para realizar pedidos corretos
  Como cliente
  Eu quero saber se o item pode ser pedido, o valor total e o tempo estimado

  Contexto:
    Dado que o cardápio contém os itens:
      | item         | preco |
      | x-bacon      | 25.00 |
      | x-salada     | 22.00 |
      | batata frita | 12.00 |

  @feliz
  Cenário: Pedido simples de item existente
    Dado que o cliente faz o pedido de "x-bacon"
    E quantidade igual a 1
    Então o sistema deve retornar o valor total 25

  @inexistente
  Cenário: Pedido de item inexistente
    Dado que o cliente faz o pedido de "hot-dog"
    E quantidade igual a 1
    Então o sistema deve retornar um IllegalArgumentException com mensagem "Item indisponível no cardápio"

  @quantidade
  Cenário: Pedido com quantidade inválida
    Dado que o cliente faz o pedido de "x-salada"
    E quantidade igual a 0
    Então o sistema deve retornar um IllegalArgumentException com mensagem "Quantidade inválida"

  @desconto
  Cenário: Pedido com desconto de 10 por cento
    Dado que o cliente faz o pedido de "batata frita"
    E quantidade igual a 2
    E desconto igual a 10
    Então o sistema deve retornar 21,6
  
  @tempo
  Cenário: Calcular tempo estimado de preparo
    Dado quantidade igual a 5
    Então o sistema de retorna tempo estimado igual a 18