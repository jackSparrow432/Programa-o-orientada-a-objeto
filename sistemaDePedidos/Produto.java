package sistemaDePedidos;

public class Produto{
    protected String nome;
    protected double preco;
    protected int estoque;
    protected String id;
    protected String descricao;

    public Produto(String nome, double preco){
        this.nome = nome;
        this.preco = preco;
    }

    public double getPreco(){
        return preco;
    }

    public String getId(){
        return id;
    }

    public void adicionarEstoque(int estoque){
        this.estoque += estoque;
    }
}