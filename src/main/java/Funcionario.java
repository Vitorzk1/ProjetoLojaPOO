public class Funcionario extends Pessoa{
    //atributos
    private String cargo;
    private double salario;
    
    //construtor
    public Funcionario(String nome, String cpf, Endereco endereco, String cargo, double salario){
        super(nome, cpf, endereco);
        this.cargo = cargo;
        this.salario = salario;
    }
    
    //getters
    public String getCargo(){return cargo;}
    public double getSalario(){return salario;}
    
    //setters
    public void setCargo(String cargo){this.cargo = cargo;}
    public void setSalario(double salario){this.salario = salario;}
    
    //metodo para exibir informações
    public String exibirDetalhes(){
    return super.exibirDetalhes()+", Cargo: "+cargo+", Salario:"+salario;
    }
}
