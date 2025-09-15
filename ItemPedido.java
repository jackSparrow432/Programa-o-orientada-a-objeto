package atv5;

public class ItemPedido {
    private Produto produto;
    private int quantidade;

    public ItemPedido(Produto produto, int quantidade){
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public Double getsubtotal(){
        double subtotal = produto.preco * this.quantidade;
        return subtotal; 
    }
}

