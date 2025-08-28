package com.mycompany.projetoexemplo_2bb;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Venda {
    //atributos
    private Cliente cliente;
    private Funcionario funcionario;
    //adicionar produtos depois
    private LocalDateTime data;
    private ArrayList<Calca> calca;
    private ArrayList<Camiseta> camiseta;
    private double total;
    
    //construtor
    public Venda(Cliente cliente, Funcionario funcionario){
        this.cliente=cliente;
        this.funcionario=funcionario;
        //adicionar depois de produtos
        this.camiseta = new ArrayList<>();
        this.calca = new ArrayList<>();
        this.data = LocalDateTime.now();
        this.total=0.0;
    }
    //metodos getter para total cliente e funcionario
    public double getTotal(){
        return this.total;
    }
    public Funcionario getFuncionario(){
        return funcionario;
    }
    public Cliente getCliente(){
        return cliente;
    //criar depois metodos para adicionar produtos
    public void adicionarCamiseta(Camiseta c, int quant){
        if(c.diminuirEstoque(quant)){
            for(int i = 0; i this.camisetas.add(c);
           }
    this.total+=c.getPreco()*quant;
    System.out.println(quant+"x"+c.getNome()+"adicionada a venda.");
    }else{
    System.out.println("Erro: não tem estoque para "+c.getNome()+"Disponivel: "+c.getQuantEstoque());
    }
    }

    public void adicionarCalca(Camiseta l, int quant){
        if(l.diminuirEstoque(quant)){
            for(int i = 0; i this.camisetas.add(l);
        }
        this.total+=l.getPreco()*quant;
        System.out.println(quant+"x"+l.getNome()+"adicionada a venda.");
    }else{
        System.out.println("Erro: não tem estoque para "+l.getNome()+"Disponivel: "+l.getQuantEstoque());
}
}
    //criar depois metodo para finalizar a venda
    
    //metodo exibir detalhes
    public String exibirDetalhes(){
        return "incompleto";
        String dataFormatada = data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        //cabecalho do recibo
        String recibo = "====== RECIBO DE VENDA ======/n";
        recibo+="Data: "+dataFormatada+"/n";
        recibo+="Cliente: "+cliente.getNome()+"/n";
        recibo+="Funcionario: "+funcionario.getNome()+"/n";
        recibo+="------------------------------------/n";
        recibo+="Itens: /n";
        
        //verificar se tem algum item
        if(camiseta.isEmpty()&&calca.isEmpty()){
            recibo+=" Sem itens na venda. /n";
        }else{
            //adicionar cada camiseta no recibo
            for(Camiseta camiseta : camiseta){
                recibo+=" Camiseta: "+camiseta.getNome()+" - R$"+String.format("%.2f" , camiseta.getPreco())+"/n";
            }
            //adicionar cada calça no recibo
            for(Calca calca : calca){
                recibo+=" - Calça: "+calca.getNome()+" - R$"+String.format("%.2f", calca.getPreco())+"/n";
            }
            //adiciona o total no rodapé
            recibo+="------------------------------------/n";
            recibo+="TOTAL: R$"+String.format("%.2f",total)+"/n";
            recibo+="========================================/n";
                    
                    return recibo;
        }
    }
}
