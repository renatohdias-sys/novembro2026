public class ContaBancaria{

    //atributos
    String titular;
    int numeroAgencia;
    int numeroConta;
    double saldo;
    double valoresdepositados;
    double valoresretirados;

    //construtor
    public ContaBancaria(String titular, int numeroAgencia, int numeroConta){

        this.titular = titular;
        this.numeroAgencia = numeroAgencia;
        this.numeroConta = numeroConta;
        this.saldo = 0.0;
    }

    //métodos

    public void depositar(double valor){
        if(valor <= 0){
            system.out.println("Valor inválido para depósito.");
            saldo += valor;
            return;
        }
    }

    public double consultarSaldo(e valor){
            return saldo;
        }

    
    public void sacar(double valor){
        if(valor <= 0 ) {
            System.out.println(("Valor inválido para saque.")
            return;
        }
        if(valor > saldo){
            System.out.println("saldo insuficiente para saque.");
            return;
        }
        saldo -= valor;
    }
}
