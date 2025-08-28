public class Camiseta extends Produto{
    //sem atributos
    
    //construtor
    public Camiseta(String nome, double preco, String tamanho, int quantEstoque){
        super(nome, preco, tamanho, quantEstoque);
    }
    
    //exibir detalhes
    public String exibirDetalhes(){
        return "Camiseta: "+super.exibirDetalhes();
    }
}
