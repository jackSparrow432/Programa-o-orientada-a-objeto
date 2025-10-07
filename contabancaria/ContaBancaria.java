package contabancaria;

public class ContaBancaria {
    public static void main(String[] args){
        classeConta conta = new classeConta();
        conta.setDepositar(100);
        conta.setSacar(30);
        conta.exibirdados();
    }
}
