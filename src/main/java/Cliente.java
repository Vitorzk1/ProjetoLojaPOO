import java.util.ArrayList;

public class Cliente extends Pessoa{
    //atributos adicional
    private ArrayList<Venda> historicoCompras;
    
    //construtores
    public Cliente (String nome, String cpf, Endereco endereco){
        super(nome, cpf, endereco);
        this.historicoCompras = new ArrayList<Venda>();
    }
    
    //metodo para adicionar compra
    public void adicionarCompra(Venda venda){
        historicoCompras.add(venda);
    }
    
    //metodo para listar compras
    public void listarCompras(){
        System.out.println("Historico de compras de "+getNome()+" : ");
        if (historicoCompras.isEmpty()){
            System.out.println("Nenhuma compra registrada.");
        } else{
            for (Venda venda : historicoCompras){
                System.out.println(venda.exibirDetalhes());
            }
        }
    }
    
    //metodo para exibir detalhes
    public String exibirDetalhes(){
        return super.exibirDetalhes() + ", Número de compras:    "+historicoCompras.size();
    }
}
