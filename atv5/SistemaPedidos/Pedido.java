package atv5;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Pedido{
    LocalDate data;
    Cliente cliente;
    List<ItemPedido> itens = new ArrayList<>();
    Ipagamento MetodoDePagamento;

    public void adicionarItem(Produto produto, int quantidade){
        ItemPedido item = new ItemPedido(produto, quantidade);
        itens.add(item);
    }

    public double CalcularTotal(){
        double total = 0;
        for(ItemPedido item : itens){
            total+=item.getsubtotal();
        }
        return total;
    }
}