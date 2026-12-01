package contaBancaria;

public class Main {

    public static void main(String[] args) {

        // Criando uma conta bancária
        ContaBancaria conta = new ContaBancaria(
            "Carla Gomes", 1001, 47101
        );

        // Consultando o saldo inicial
        System.out.println("Saldo inicial: R$ " + conta.getSaldo());

        // Realizando depósito
        conta.depositar(500);
        System.out.println("Saldo após depósito: R$ " + conta.getSaldo());

        // Realizando saque
        conta.sacar(300);

        // Consultando titular
        System.out.println("Titular: " + conta.getTitular());

        // Alterando titular
        conta.setTitular("Carla Gomes Souza");

        // Exibindo os dados atualizados
        System.out.println("\n=== DADOS DA CONTA ===");

        System.out.println("Titular: " + conta.getTitular());
        System.out.println("Agência: " + conta.getNumeroAgencia());
        System.out.println("Conta: " + conta.getNumeroConta());
        System.out.println("Saldo final: R$ " + conta.getSaldo());
    }
}