package com.mycompany.projetoexemplo_2bb;


public class Calca extends Produto {
    //CONSTRUTOR
    public Calca(String nome, double preco, String tamanho, int quantidadeEstoque){
        super(nome, preco, tamanho, quantidadeEstoque);
    }
    


//exibir detalhes
public String exibirDetalhes(){
    return "Calça: "+super.exibirDetalhes();
}}

