public abstract class Pessoa {
    //atributos 
    protected String nome;
    protected String cpf;
    protected Endereco endereco; //composição - pessoa "tem um" endereço
    
    //construtor
    public Pessoa(String nome, String cpf, Endereco endereco){
    this.nome = nome;
    this.cpf = cpf;
    this.endereco = endereco;
    }
    
    //getters
    public String getNome(){return nome;}
    public String getCpf() {return cpf;}
    public Endereco getEndereco() {return endereco;}
    
    //setters
    public void setNome(String nome){this.nome = nome;}
    public void setCpf(String cpf){this.cpf = cpf;}
    public void setEndereco(Endereco endereco){this.endereco = endereco;}
    
    //metodo exibir informações -- incluindo endereço
    public String exibirDetalhes(){
        return "Nome: "+nome+", CPF: "+cpf+", Endereço: "+endereco.exibirDetalhes();
    }
}
