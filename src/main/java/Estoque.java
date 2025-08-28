import java.util.ArrayList;


public class Estoque {
    //ATRIBUTOS
    private ArrayList<Camiseta> estoqueCamiseta;
    private ArrayList<Calca> estoqueCalca;
    //CONSTRUTOR
    public Estoque(){
        this.estoqueCamiseta = new ArrayList<Camiseta>();
        this.estoqueCalca = new ArrayList<Calca>();
        }
    
    //MÉTODO PARA ADICIONAR CAMISETA
    public void adicionarCamiseta (Camiseta camiseta){
        estoqueCamiseta.add(camiseta);
        System.out.println("Camiseta "+camiseta.getNome()+" adicionada ao estoque.");
    }
    
    //METODO PARA BUSCAR CAMISETA POR NOME
    public Camiseta buscarCamisetaPorNome(String nome){
        
    for(Camiseta c : estoqueCamiseta){
    if(c.getNome().equalsIgnoreCase(nome))
return c;
        }
    
    
}
    //METODO PARA CONSULTAR ESTOQUE CAMISETAS
    public void consultarEstoqueCamisetas(){
        System.out.println("Nenhuma camiseta em estoque.");
    }else{
    for(Camiseta c : estoqueCamiseta){
        System.out.println(c.exibirDetalhes());
    }
    }
    
    //METODO PARA REPOR ESTOQUE CAMISETA
    public void reporEstoqueCamiseta(String nome, int quantidade){
        Camiseta c = buscarCamisetaPorNome(nome);
        
    }else{
    System.out.println("Camiseta nao encontrada no estoque.");
}
}

//MÉTODO PARA ADICIONAR CAlCA
public void adicionarCalca (Calca calca){
        estoqueCalca.add(calca);
        System.out.println("Camiseta "+calca.getNome()+" adicionada ao estoque.");
    }
//METODO PARA BUSCAR CALCA POR NOME
public Calca buscarCalcaPorNome(String nome){
        
    for(Calca c : estoqueCamiseta){
    if(c.getNome().equalsIgnoreCase(nome))
return c;
        }
    
    
}
//METODO PARA CONSULTAR ESTOQUE CALCA
public void consultarEstoqueCalca(){
        System.out.println("Nenhuma calça em estoque.");
    }else{
    for(Calca c : estoqueCamiseta){
        System.out.println(c.exibirDetalhes());
    }
    }
//METODO PARA REPOR ESTOQUE CALCA
public void reporEstoqueCalca(String nome, int quantidade){
        Calca c = buscarCalcaPorNome(nome);
        
    }else{
    System.out.println("Calça nao encontrada no estoque.");
}
}