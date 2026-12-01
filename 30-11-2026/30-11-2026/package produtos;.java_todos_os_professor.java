package produtos;

public class Produto {

  //Atributos
  String nome;
  double preco;
  int quantidade;

  //Construtor
  public Produto(String nome, double preco, int quantidade) {
    this.nome = nome;
    this.preco = preco;
    this.quantidade = quantidade;

  }

  public void adicionarEstoque(int qtd){
    if(qtd <= 0){
      System.out.println("A quantidade deve ser maior que zero.");
      return;
    }
    quantidade +=qtd;
 }

  public double calcularValorTotal(){
  return quantidade * preco;
 }

 public void exibir(){
  System.out.printf("Nome: %s\n", nome);
  System.out.printf("Preço: %.2f\n", preco);
  System.out.printf("Quantidade: %d\n", quantidade);
 }

 public void removerEstoque(int qtd){
  if(qtd <= 0){
    System.out.println("A quantidade deve ser maior que zero.");
    return;
  }
  if(qtd > quantidade){
    System.out.println("Não há estoque suficiente para remover.");
    return;
  }
  quantidade -= qtd;

 }
 }


package produtos;

import java.util.Scanner;

public class TesteProduto {
  public static void main(String[] args) throws Exception {

    Scanner sc = new Scanner(System.in).useLocale(java.util.Locale.US);
    System.out.print("Digite o nome do produto: ");
    String nome = sc.nextLine();
    System.out.print("Digite o preço do produto: ");
    double preco = sc.nextDouble();
    System.out.print("Digite a quantidade em estoque: ");
    int quantidade = sc.nextInt();

    sc.close();

    // Criação do objeto Produto
    Produto produto = new Produto(nome, preco, quantidade);    

    produto.exibir();
    produto.adicionarEstoque(10);
    produto.exibir();
    produto.removerEstoque(3);
    produto.exibir();
    produto.removerEstoque(20);
    produto.exibir();
    produto.removerEstoque(0);
    produto.exibir();

    double total = produto.calcularValorTotal();
    System.out.printf("Valor em estoque: R$ %.2f%n", total);
  }
}


package contaBancaria;


  public class ContaBancaria {

  //atributos
  private String titular;
  private int numeroAgencia;
  private int numeroConta;
  private double saldo;
  

  //construtor
  public ContaBancaria(String titular, int numeroAgencia, int numeroConta){

    this.titular = titular;
    this.numeroAgencia = numeroAgencia;
    this.numeroConta = numeroConta;
    this.saldo = 0.0;    
  }

  //métodos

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

  public void setTitular(String titular){
    if(titular.isBlank()){
      System.out.println("Nome do Titular inválido.");
      return;

    }
    this.titular = titular;
  } 

  public void depositar(double valor){
    if(valor <= 0){
      System.out.println("Valor inválido para depósito.");
      return;
    }
    saldo += valor;
  }
  

  public void sacar(double valor){
    if(valor <=0){
      System.out.println("Valor inválido para saque.");
      return;
    }
    if(valor > saldo){
      System.out.println("Saldo insuficiente para saque.");
      return;
    }
    saldo -= valor;

  }  

}



package contaBancaria;
     





