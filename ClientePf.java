package atv5;

public class ClientePf extends Cliente{
    private String cpf;
    
    public ClientePf(String nome, String email, String cpf){
        super(nome,email);
        this.cpf = cpf;
    }

    public String getcpf(){
        return cpf;
    }
}