package atv5;

public class PagamentoCartaoCredito implements Ipagamento{
    private String numeroCartao;

    public PagamentoCartaoCredito(String numeroCartao){
        this.numeroCartao = numeroCartao;
    }
    
    public boolean ProcessarPagamento(double valor){
        if(valor<200){
            return true;
        }
        else
        return false;

    }

    public String getNumeroCarto(){
        return numeroCartao;
    }
}