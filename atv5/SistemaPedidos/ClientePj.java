package atv5;

public class ClientePj extends Cliente{
    private String cnpj;

    public ClientePj(String nome, String email, String cnpj){
        super(nome, email);
        this.cnpj = cnpj;
    }
    public String getcnpj(){
        return cnpj;
    }
}