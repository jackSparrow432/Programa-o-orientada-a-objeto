package sistemaDePedidos;

public interface Ipagamento {
    public boolean ProcessarPagamento(double valor);
    public StatusPagamento getStatus();
}