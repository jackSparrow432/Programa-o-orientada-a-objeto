package Spring.SistemaDePedidos;

public class Produto{
    protected String nome;
    protected String preco;
    //protected String estoque;
    protected String id;
    protected String descricao;

    public Produto(String id, String nome, String preco, String descricao){
        this.nome = nome;
        this.preco = preco;
        this.descricao = descricao;
        this.id = id;
        //this.estoque = estoque;
    }

    public String getId(){
        return id;
    }

    /*public void adicionarEstoque(int estoque){
        this.estoque += estoque;
    }*/

    public String getpreco(){
        return this.preco;
    }

    public String getName(){
        return nome;
    }

    /*public String getEstoque(){
        return this.estoque;
    }*/
}