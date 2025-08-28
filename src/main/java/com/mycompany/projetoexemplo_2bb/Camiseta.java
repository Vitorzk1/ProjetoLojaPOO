
package com.mycompany.projetoexemplo_2bb;


public class Camiseta extends Produto {
    //CONSTRUTOR
    public Camiseta(String nome, double preco, String tamanho, int quantidadeEstoque){
        super(nome, preco, tamanho, quantidadeEstoque);
    }
    


//exibir detalhes
public String exibirDetalhes(){
    return "Camiseta: "+super.exibirDetalhes();
}}
    

