package contabancaria;

public class classeConta{

    
    int numeroConta = 1313;
    String titular = "jair";
    double saldo = 100.37;
    

    void setSacar(double sacar){
        if((this.saldo - sacar) >= 0){
            this.saldo -= sacar;
        }

        else{
            System.out.println("nao ha saldo suficiente");
        }
    }

    void setDepositar(double depositar){
        this.saldo += depositar;
    }

    void exibirdados(){
        
        System.out.println("titular: "+this.titular);
        System.out.println("numero da conta: "+this.numeroConta);
        System.out.println("saldo: "+this.saldo);
    }
}