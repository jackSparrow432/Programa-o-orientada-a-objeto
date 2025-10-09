package atv5;

public abstract class Cliente {
    protected String nome;
    protected String email; 

    public Cliente(String nome, String email){
        this.nome = nome;
        this.email = email;
    }
}