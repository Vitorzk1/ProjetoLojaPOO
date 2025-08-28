import java.util.ArrayList;

public class Loja implements ICadastro {
    //ATRIBUTOS
    private ArrayList<Cliente> clientes;
    private ArrayList<Funcionario> funcionarios;
    private ArrayList<Venda> vendas;
    private Estoque estoque;
    //CONSTRUTOR
    public Loja(){
        this.clientes = new ArrayList<>();
        this.funcionarios = new ArrayList<>();
        this.vendas = new ArrayList<>();
        this.estoque = new Estoque();
    }

    @Override
    public void cadastrarCliente(String nome, String cpf, String rua, String numero, String bairro, String cidade, String estado, String cep) {
      
       //CRIAR O OBJETO ENDERECO
       Endereco endereco = new Endereco(rua, numero, bairro, cidade, estado, cep);
       //CRIAR OBJETO CLIENTE
       Cliente cliente = new Cliente(nome, cpf, endereco);
       //ADICIONAR O CLIENTE NA LISTA DE CLIENTES
       clientes.add(cliente);
       //MENSAGEM
       System.out.println("Cliente "+nome+" cadastrado com sucesso.");
        
    }

    @Override
    public void cadastrarFuncionario(String nome, String cpf, String rua, String numero, String bairro, String cidade, String estado, String cep, String cargo, double salario) {
        
        //INSTANCIAR O ENDERECO
        Endereco endereco(rua, numero, bairro, cidade, estado, cep);
        //INSTANCIAR O FUNCIONARIO
        Funcionario funcionario = new Funcionario(nome, cpf, endereco, cargo, salario);
        //ADICIONAR O FUNCIONARIO NA LISTA FUNCIONARIOS
        funcionrios.add(funcionario);
        //MENSAGEM
        System.out.println("Funcionario "+nome+" cadastrado com sucesso.");
    }

    @Override
    public void cadastrarCamiseta(String nome, double preco, String tamanho, int quantidadeEstoque) {
     //INSTANCIAR A CAMISETA
     Camiseta camiseta = new Camiseta(nome, preco, tamanho, quantEstoque);
     //chamar o metodo adicionar camiseta que fica dentro do estoque
     estoque.adicionarCamiseta(camiseta);
    }

    @Override
    public void cadastrarCalca(String nome, double preco, String tamanho, int quantidadeEstoque) {
        //INSTANCIAR A CALCA
     Calca calca = new Calca(nome, preco, tamanho, quantEstoque);
     //chamar o metodo adicionar camiseta que fica dentro do estoque
     estoque.adicionarCalca(calca);
    }
    //METODO REALIZAR VENDA
    public void realizarVenda(Venda v){
        v.finalizarVenda();//primeiro finalizamos a venda.
        
        //verficar se a venda é válida
            if(v.getTotal()>0){
                //adicionar a venda ao histórico geral da escola
                this.vendas.add(v);
                //conectamos a venda ao cliente
                Cliente clienteDaVenda = v.getCliente(); //obtem o cliente da venda/copra
                if(clienteDaVenda!=null){
                    clienteDaVenda.adicionarCompra(v);//adiconando a venda ao historico da compra
                }
                System.out.println("Venda registrada com sucesso no histórico da loja e do cliente");
                System.out.println(v.exibirDetalhes());
            }
    }
    
    //metodo para listar clientes
    public void listarClientes(){
        System.out.println(" - - - - - Lista de Clientes - - - - - ");
        if(clientes.isEmpty()){
            System.out.println("Nenhum cliente cadastrado.");
        }else{
            for(Cliente c: clientes){
                System.out.println(c.exibirDetalhes());
            }
        }
    }

    //metodo para listar funcinarios
    public void listarFuncionarios(){
        System.out.println(" - - - - - Lista de Funcionarios - - - - - ");
        if(funcionarios.isEmpty()){
            System.out.println("Nenhum funcionario cadastrado.");
        }else{
            for(Funcionario f: funcionarios){
                System.out.println(f.exibirDetalhes());
            }
        }
    }

    //metodo para listar vendas
     public void listarVendas(){
        System.out.println(" - - - - - Lista de Vendas - - - - - ");
        if(vendas.isEmpty()){
            System.out.println("Nenhuma venda foi cadastrada.");
        }else{
            for(Venda v: vendas){
                System.out.println(v.exibirDetalhes());
            }
        }
//METODO BUSCAR CLIENTE POR CPF
public Cliente buscarClientePorCpf(String cpf){
    for(Cliente c : clientes){
 if(c.getCpf().equals(cpf)){
return c;
}

}
return null;
}
//METODO PARA BUSCAR FUNCIONARIO POR CPF
public Funcionario buscarFuncionarioPorCpf(String cpf){
    for(Funcionario : funcionarios){
 if(f.getCpf().equals(cpf)){
return f;
}

}
return null;
}
public Camiseta buscarCamisetaPorNome(String nome){
    return estoque.buscarCamisetaPorNome(nome);
}
public Calca buscarCalcaPorNome(String nome){
    return estoque.buscarCalcaPorNome(nome);
}
public void consultarEstoqueCamisetas(){
    estoque.consultaEstoqueCamisetas();
    
}
public void reporEstoqueCamiseta(String nome, int quantidade){
    estoque.reporEstoqueCamiseta(nome, quantidade);
    
}
public void reporEstoqueCalca(String nome, int quantidade){
    estoque.reporEstoqueCalca(nome, quantidade);
}

}


    
    

