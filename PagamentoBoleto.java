package atv5;

public class PagamentoBoleto implements Ipagamento{
    private String codigoBarras;
    
    public PagamentoBoleto(String codigoBarras){
        this.codigoBarras = codigoBarras;
    }

    public boolean ProcessarPagamento(double valor){
        if(valor>1000){
            return false;
        }
        else
        return true;
    }

    public String getCodigoBarras(){
        return codigoBarras;
    } 
}
