
package com.mycompany.projetoexemplo_2bb;
import java.util.Scanner;
public class ProjetoExemplo_2BB {
    private  static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
    }
    private static void exibirMenu(){
        System.out.println("===Menu da loja de roupas===");
        System.out.println("1 - Cadastrar Cliente");
        System.out.println("2 - Cadastrar funcionario");
        System.out.println("3 - Cadastrar Camiseta no Estoque");
        System.out.println("4 - Cadastrar Calca no estoque");
        System.out.println("5 - Realizar venda");    
        System.out.println("6 - ");
        System.out.println("7 - Consultar Estoque de calcas");
        System.out.println("8 - Repor estoque de camiseta");
        System.out.println("9 - Repor estoque de calcas");
        System.out.println("10 - Listar clientes");
        System.out.println("11 - Listar funcionarios");
        System.out.println("12 - listar vendas");
        System.out.println("13 - sair");
        System.out.print("Escolha uma opcao");
    }
    private static Endereco coletarDadosEndereco() {
    System.out.print("Rua: ");
    String rua = scanner.nextLine();
    System.out.print("Numero: ");
    String numero = scanner.nextLine();
    System.out.print("Bairro: ");
    String bairro = scanner.nextLine();
    System.out.print("Cidade: ");
    String cidade = scanner.nextLine();
    System.out.print("Estado: ");
    String estado = scanner.nextLine();
    System.out.print("CEP: ");
    String cep = scanner.nextLine();
    return new Endereco(rua, numero, bairro, cidade, estado, cep);
}
    private static void cadastrarCliente(Loja loja) {
    System.out.println("--- Cadastro de Cliente---");
    System.out.print("Nome: ");
    String nome = scanner.nextLine();
    System.out.print("CPF: ");
    String cpf = scanner.nextLine();
    Endereco endereco = coletarDadosEndereco();
    loja.cadastrarCliente(nome, cpf, endereco.getRua(), endereco.getNumero(), endereco.getBairro(), endereco.getCidade(), endereco.getEstado(), endereco.getCep());
}
    private static void cadastrarFuncioario(Loja loja){
        System.out.println("Cadastro de funcionario");
        System.out.println("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        Endereco endereco = coletarDadosEndereco();
        System.out.print("Cargo: ");
        String cargo = scanner.nextLine();
        System.out.print("Salario: R$");
        double salario = scanner.nextDouble();
        scanner.nextLine();
        loja.cadastrarFuncionario(nome, cpf, endereco.getRua(), endereco.getNumero(),endereco.getBairro(),endereco.getCidade(),endereco.getEstado()
                ,endereco.getCep(), cargo, salario);
    }
    private static void cadastrarCamiseta(Loja loja){
        System.out.println("Cadastro de Camiseta");
        System.out.println("Nome da camiseta: ");
        String nome = scanner.nextLine();    
        System.out.print("Preco: R$");
        double preco = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Tamanho: ");
        String tamanho = scanner.nextLine();
        System.out.println("Quantidade em estoque: ");
        int qtd = scanner.nextInt();
        scanner.nextLine();
        loja.cadastrarCamiseta(nome, preco, tamanho, qtd);
}
    private static void cadastrarCamiseta(Loja loja) {
        System.out.println("Cadastro de Camiseta");
        System.out.println("Nome da camiseta: ");
        String nome = scanner.nextLine();
        System.out.print("Preco: R$");
        double preco = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Tamanho: ");
        String tamanho = scanner.nextLine();
        System.out.println("Quantidade em estoque: ");
        int qtd = scanner.nextInt();
        scanner.nextLine();
      loja.cadastrarCamiseta(nome, preco, tamanho, qtd);
}
    private static void reporEstoqueCamiseta(Loja loja) {
        System.out.println("Repor Estoque de camiseta");
        System.out.println("nome da camiseta: ");
        String nome = scanner.nextLine();
        System.out.print("Quantidade a repor: ");
        int qtd = scanner.nextInt();
        scanner.nextLine();
        loja.reporEstoqueCamiseta(nome, qtd);
}

private static void reporEstoqueCalca(Loja loja) {
        System.out.println("Repor Estoque de calca");
        System.out.println("nome da calca: ");
        String nome = scanner.nextLine();
        System.out.print("Quantidade a repor: ");
        int qtd = scanner.nextInt();
        scanner.nextLine();
        loja.reporEstoqueCalca(nome, qtd);
}

private static void realizarVenda(Loja loja) {
    System.out.println("realizar nova venda");
    System.out.println("CPF do cliente: ");
    String cpfCliente = scanner.nextLine();
    Cliente cliente = loja.buscarClientePorCpf(cpfCliente);
    if (cliente == null) {
        System.out.println("Erro: cliente com CPF" + cpfCliente + "nao encontrado.");
        return;
}

        System.out.println("cpf do funcionario");
        String cpffuncionario = scanner.nextLine();
        Funcionario funcionario = loja.buscarFuncionarioPorCpf(cpfFuncionario);
        if(funcionario==null)  {
            System.out.println("erro: funcionario com CPF"+cpfFuncionario+" nao encontrado.");
            return;

        }
        Venda venda = new Venda(cliente, funcionario);
        String continuar;
        do{
            System.out.println("adicionar item na compra (1 - Camiseta, 2 - calca");
            int tipoProduto = scanner.nextInt();
            scanner.nextLine();
            if(tipoProduto==1){System.out.println("Nome da camiseta: ");
                String nomeCamiseta = scanner.nextLine();
                Camiseta camiseta = loja.buscarCamisetaPorNome(nomeCamiseta);
                if (camiseta != null) {
                    System.out.println("Digite a quantidade: ");
                    int qtd = scanner.nextInt();
                    scanner.nextLine();
                    venda.adicionarCamiseta(camiseta, qtd);
                } else {
                    System.out.println("Erro: Camiseta não encontrada");
                }

                if (tipoProduto == 2) {
                    System.out.println("Nome da calca: ");
                    String nomeCalca = scanner.nextLine();
                    Calca calca = loja.buscarCalcaPorNome(nomeCalca);
                    if (calca != null) {
                        System.out.println("Digite a quantidade: ");
                        int qtd = scanner.nextInt();
                        scanner.nextLine();
                        venda.adicionarCalca(calca, qtd);
                    } else {
                        System.out.println("Erro: Calca não encontrada");
                    }else{
                            System.out.println("Opcao de produto invalida.");
                            }
                    System.out.print("adicionar outro produto? (s/n)");
                    continuar = scanner.nextLine();
                }while(continuar.equalsIgnoreCase("s"));
                    }
                    
      }while(continuar.equalsIgnoreCase("s"));

