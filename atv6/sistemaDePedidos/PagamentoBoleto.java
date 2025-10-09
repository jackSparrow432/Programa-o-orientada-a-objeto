package sistemaDePedidos;
import java.time.LocalDate;

public class PagamentoBoleto implements Ipagamento{
    private String codigoBarras;
    private LocalDate dataVencimento;
    private double valor;
    private StatusPagamento statusPagamento;

    public PagamentoBoleto(String codigoBarras){
        this.codigoBarras = codigoBarras;
    }

    public boolean ProcessarPagamento(double valor){
        return true;
    }

    public String getCodigoBarras(){
        return codigoBarras;
    }

    public StatusPagamento getStatus(){
        return statusPagamento;
    }
}
