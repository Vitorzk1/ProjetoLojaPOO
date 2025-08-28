import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Venda {
    //atributos
    private Cliente cliente;
    private Funcionario funcionario;
    private ArrayList<Camiseta> camisetas;
    private ArrayList<Calca> calcas;
    private LocalDateTime data;
    private double total;
    
    //construtor
    public Venda(Cliente cliente, Funcionario funcionario){
        this.cliente = cliente;
        this.funcionario = funcionario;
        this.camisetas = new ArrayList<>();
        this.calcas = new ArrayList<>();
        this.data = LocalDateTime.now();
        this.total = 0.0;
    }
    
    //metodos getter para total cliente e funcionário
    public double getTotal(){
        return this.total;
    }
    public Cliente getCliente(){
        return cliente;
    }
    public Funcionario getFuncionario(){
        return funcionario;
    }
    
    //criar depois metodos para adicionar produtos
    public void adicionarCamiseta(Camiseta c, int quant){
        if(c.diminuirEstoque(quant)){
            for(int i = 0; i<quant; i++ ){
                this.camisetas.add(c);
            }
            this.total+=c.getPreco()*quant;
            System.out.println(quant+"x"+c.getNome()+"adicionada a venda.");
        }else{
            System.out.println("Erro: não tem estoque para "+c.getNome()+"Disponivel: "+c.getQuantEstoque());
        }
    }

    public void adicionarCalca(Calca calca, int quant){
        if(calca.diminuirEstoque(quant)){
            for(int i = 0; i<quant; i++ ){
                this.calcas.add(calca);
            }
            this.total+=calca.getPreco()*quant;
            System.out.println(quant+"x"+calca.getNome()+"adicionada a venda.");
        }else{
            System.out.println("Erro: não tem estoque para "+calca.getNome()+"Disponivel: "+calca.getQuantEstoque());
        }
    }
    //criar depois metodo para finalizar a venda
    public void finalizarVenda(){
        if(this.total>0){
            System.out.println("Venda finalizada! Total: R$"+String.format("%.2f", total));
        } else{
            System.out.println("Venda cancelada pois nenhum item foi adicionado.");
        }
    }

    //exibir detalhes
    public String exibirDetalhes(){
        
        String dataFormatada = data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        //cabeçalho do recibo
        String recibo = "===== RECIBO DE VENDA =====\n";
        recibo+="Data: "+dataFormatada+"\n";
        recibo+="Cliente: "+cliente.getNome()+"\n";
        recibo+="Funcionário: "+funcionario.getNome()+"\n";
        recibo+="----------------------------------------\n";
        recibo+="Itens: \n";
            
        //verificar se tem algum item
        if(camisetas.isEmpty()&&calcas.isEmpty()){
            recibo+=" Sem itens na venda. \n";
        }else{
            //adicionar cada camiseta no recibo
            for(Camiseta camiseta : camisetas){
                recibo+=" Camiseta: "+camiseta.getNome()+" - R$"+String.format("%.2f" , camiseta.getPreco())+"\n";
            }
            //adicionar cada calça no recibo
            for(Calca calca : calcas){
                recibo+=" - Calça: "+calca.getNome()+" - R$"+String.format("%.2f", calca.getPreco())+"\n";
            }
        }
        //adicionar total no rodapé
        recibo+="------------------------\n";
        recibo+="TOTAL: R$"+String.format("%.2f" , total)+"\n";
        recibo+="===========================================\n";
        
        return recibo;
    }  
}