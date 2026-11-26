public class MainExercicio1{
    public static void main(String[] args) throws Exception {

    ContaBancaria conta1 = new ContaBancaria("Carla Dias",102, 20011);
    ContaBancaria conta2 = new ContaBancaria("Diego Lima",103, 20012);
    ContaBancaria conta3 = new ContaBancaria("Ana Souza",104, 20013);

    System.out.println("Titular: " + conta1.titular + " - Agência: " 
    + conta1.numeroAgencia + " - Conta: " 
    + conta1.numeroConta + " - Saldo: " 
    + conta1.saldo);

    System.out.println("Titular: " + conta2.titular + " - Agência: " 
    + conta2.numeroAgencia + " - Conta: " 
    + conta2.numeroConta + " - Saldo: " 
    + conta2.saldo);

    System.out.println("Titular: " + conta3.titular + " - Agência: " 
    + conta3.numeroAgencia + " - Conta: " 
    + conta3.numeroConta + " - Saldo: " 
    + conta3.saldo);
    }
}