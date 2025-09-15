package atv5;

public class SistemaPedidos{
    public static void main(String[] args){
        
        Pedido pedido = new Pedido();
        PagamentoCartaoCredito cartao = new PagamentoCartaoCredito("123.456.789");
        pedido.MetodoDePagamento = cartao;
        pedido.itens.add(new ItemPedido(new Produto("tenis",75), 2));
        

        Pedido segundoPedido = new Pedido();
        segundoPedido.MetodoDePagamento = new PagamentoCartaoCredito("987.654.321");
        segundoPedido.itens.add(new ItemPedido(new Produto("teclado", 400), 1));
        segundoPedido.itens.add(new ItemPedido(new Produto("mouse", 100), 1));
        
        
        Pedido terceiroPedido = new Pedido();
        terceiroPedido.MetodoDePagamento = new PagamentoBoleto(null);
        terceiroPedido.itens.add(new ItemPedido(new Produto("violao", 800), 1));
        

        Pedido quartoPedido = new Pedido();
        quartoPedido.MetodoDePagamento = new PagamentoBoleto(null);
        quartoPedido.itens.add(new ItemPedido(new Produto("celular", 1500), 1));
        

        if(pedido.MetodoDePagamento.ProcessarPagamento(pedido.CalcularTotal())){
            System.out.println("pedido aprovado");
        }

        else{
            System.out.println("pedido reprovado");
        }

        if(segundoPedido.MetodoDePagamento.ProcessarPagamento(segundoPedido.CalcularTotal())){
            System.out.println("segundo pedido aprovado");
        }

        else{
            System.out.println("segundo pedido reprovado");
        }
        
        if(terceiroPedido.MetodoDePagamento.ProcessarPagamento(terceiroPedido.CalcularTotal())){
        System.out.println("terceiro pedido aprovado");

        }

        else{
            System.out.println("terceiro pedido reprovado");
        }
        
        if(quartoPedido.MetodoDePagamento.ProcessarPagamento(quartoPedido.CalcularTotal())){
        System.out.println("quarto pedido aprovado");
        }

        else{
            System.out.println("quarto pedido reprovado");
        }
    }
}
