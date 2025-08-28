import java.util.ArrayList;

public class Estoque {
    //atributos
    private ArrayList<Camiseta> estoqueCamisetas;
    private ArrayList<Calca> estoqueCalcas;
    
    //construtor
    public Estoque(){
        this.estoqueCamisetas = new ArrayList<Camiseta>();
        this.estoqueCalcas = new ArrayList<Calca>();
    }
    
    //metodo para adicionar Camiseta
    public void adicionarCamiseta (Camiseta camiseta) {
        estoqueCamisetas.add(camiseta);
        System.out.println("Camiseta "+camiseta.getNome()+"Adicionada ao estoque.");
    }
    
    //metodo para buscar camiseta por nome
    public Camiseta buscarCamisetaPorNome(String nome){
        for(Camiseta c : estoqueCamisetas){
            if(c.getNome().equalsIgnoreCase(nome));{
                return c;
        }
       }   
        return null;
    }
    //metodo para consultar estoque de camisetas
    public void consultarEstoqueCamisetas(){
        System.out.println(" - - - - - Estoque de Camisetas - - - - - ");
        if(estoqueCamisetas.isEmpty()){
         System.out.println("Nenhuma camiseta em estoque.");   
        }else{
            for(Camiseta c : estoqueCamisetas){
                System.out.println(c.exibirDetalhes());
            }
        }
    }
    
    //metodo para repor o estoque camiseta
    public void reporEstoqueCamiseta(String nome, int quantidade){
        Camiseta c = buscarCamisetaPorNome(nome);
        if(c!=null){
            c.reporEstoque(quantidade);
        }else{
            System.out.println("Camiseta não encontrada no estoque");
        }
    }
    
    //metodo para adicionar calça
    public void adicionarCalca(Calca calca) {
        estoqueCalcas.add(calca);
        System.out.println("Calça "+calca.getNome()+"Adicionada ao estoque.");
    }
    
    //metodo para buscar calça  pelo nome
     public Calca buscarCalcaPorNome(String nome){
        for(Calca l : estoqueCalcas){
            if(l.getNome().equalsIgnoreCase(nome));{
                return l;
        }
       }   
        return null;
    }
    
    //metodo para consultar estoque de calça
      public void consultarEstoqueCalcas(){
        System.out.println(" - - - - - Estoque de Calças - - - - - ");
        if(estoqueCalcas.isEmpty()){
         System.out.println("Nenhuma calças em estoque.");   
        }else{
            for(Calca l : estoqueCalcas){
                System.out.println(l.exibirDetalhes());
            }
        }
    }
    
    
    //metodo para repor o estoque de camisetas
    public void reporEstoqueCalca(String nome, int quantidade){
        Calca l = buscarCalcaPorNome(nome);
        if(l!=null){
            l.reporEstoque(quantidade);
        }else{
            System.out.println("Calça não encontrada no estoque");
        }
    }
    
    
}
