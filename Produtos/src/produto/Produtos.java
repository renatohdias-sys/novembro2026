public class Produtos{

    //atributos
    String Produtos;
    int Caderno;
    int Quantidade;
    double Preco;

    //construtor
    public Produtos(String Produtos, int Caderno, int quantidade, double preco){

        this.Produtos = Produtos;
        this.Caderno = Caderno;
        this.Quantidade = Quantidade;
        this.Preco = Preco;
    }
    //métodos

    public void Estoque(double Preco){
        this.Preco = Preco;
    }
}
