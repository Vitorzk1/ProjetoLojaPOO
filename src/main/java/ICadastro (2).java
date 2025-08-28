public interface ICadastro {
    //quatro contratos
    //cadastrar cliente
    void cadastrarCliente(String nome, String cpf, String rua, String numero, String bairro, String cidade, String estado, String cep);
    //cadastrar funcionario
    void cadastrarFuncionario(String nome, String cpf, String rua, String numero, String bairro, String cidade, String estado, String cep,String cargo, double salario);
    //cadastrar camiseta
    void cadastrarCamiseta(String nome, double preco, String tamanho, int quantEstoque);
    //cadastrar calça
    void cadastrarCalca(String nome, double preco, String tamanho, int quantEstoque);
}
