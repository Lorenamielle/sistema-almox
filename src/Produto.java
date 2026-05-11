public class Produto {
    private double cod;
    private String nome;
    private int quantidade;
    private double preco;


    public Produto(double cod, String nome, int quantidade, double preco) {
        this.cod = cod;
        this.nome = nome;
        this.quantidade = quantidade;
        this.preco = preco;
    }

    public double getCod(){return cod;}
    public String getNome(){return nome;}
    public void setNome(String nome) {this.nome = nome;}
    public int getQuantidade(){return quantidade;}
    public void setQuantidade(int quantidade) {this.quantidade = quantidade;}
    public double getPreco(){return preco;}
    public void setPreco(double preco) {this.preco = preco;}

    @Override
    public String toString(){
        return "Código:" + cod + "| Nome: " + nome + "| Quantidade: " + quantidade + "| Preco: R$" + preco;
    }
}

