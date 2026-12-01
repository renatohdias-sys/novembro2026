package contaBancaria;

public class ContaBancaria {

    // Atributos privados
    private String titular;
    private int numeroAgencia;
    private int numeroConta;
    private double saldo;

    // Construtor
    public ContaBancaria(String titular, int numeroAgencia, int numeroConta) {

        if (titular == null || titular.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do titular inválido.");
        }

        if (numeroAgencia <= 0 || numeroConta <= 0) {
            throw new IllegalArgumentException("Número da agência ou conta inválido.");
        }

        this.titular = titular;
        this.numeroAgencia = numeroAgencia;
        this.numeroConta = numeroConta;
        this.saldo = 0.0;
    }

    // Getters
    public String getTitular() {
        return titular;
    }

    public int getNumeroAgencia() {
        return numeroAgencia;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    // Setter
    public void setTitular(String titular) {

        if (titular == null || titular.trim().isEmpty()) {
            System.out.println("Nome do titular inválido.");
            return;
        }

        this.titular = titular;
    }

    // Depositar dinheiro
    public void depositar(double valor) {

        if (!Double.isFinite(valor) || valor <= 0) {
            System.out.println("Valor inválido para depósito.");
            return;
        }

        saldo += valor;

        System.out.println("Depósito realizado com sucesso!");
    }

    // Sacar dinheiro
    public void sacar(double valor) {

        if (!Double.isFinite(valor) || valor <= 0) {
            System.out.println("Valor inválido para saque.");
            return;
        }

        if (valor > saldo) {
            System.out.println("Saldo insuficiente para saque.");
            return;
        }

        saldo -= valor;

        System.out.println("Saque realizado com sucesso!");
    }
}