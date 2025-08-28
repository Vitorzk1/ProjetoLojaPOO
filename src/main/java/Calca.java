public class Calca extends Produto {
    //sem atributo
    
    //construtor
    public Calca(String nome, double preco, String tamanho, int quantEstoque){
        super(nome, preco, tamanho, quantEstoque);
    }
    
    //eixbir detallhes
    public String exibirDetalhes(){
        return "Calça: "+super.exibirDetalhes();
        }}

