package produto;
public class Produto {

    //Atributos
    String nome;
    double preco;
    int quantidade;

    //construtor
    public Produto(String nome, double preco){
        this.nome = nome;
        this.preco = preco;
        this.quantidade =0;
    }

    public void adicionarEstoque(int qtd){
        if(qtd <=0){
            System.out.println("A quantidade deve ser maior que zero");
            return;
        }
        quantidade +=qtd;
}

public double calcularValorTotal(){
    return quantidade*preco;

}

public void exibir(){
    System.out.printf("Nome: %s\n" , nome);
    System.out.printf("Preço: %.2f\n" , preco);
    System.out.printf("Quantidade: %d\n" , quantidade);
}

public void removerEstoque(int qtd){
        if(qtd <=0){
            System.out.println("A quantidade deve ser maior que zero");
            return;
        }
        if(qtd > quantidade){
            System.out.println("Não é possível remover mais do que o estoque atual");
            return;
        }

        quantidade -=qtd;
    }
}
