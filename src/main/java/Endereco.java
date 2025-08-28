public class Endereco {
    //atributos
    private String rua;
    private String n;
    private String bairro;
    private String cidade;
    private String estado;
    private String cep;
    
    //construtor
    public Endereco(String rua, String n, String bairro, String cidade, String estado, String cep){
        this.rua = rua;
        this.n = n;
        this.bairro = bairro;
        this.cidade = cidade;
        this.estado = estado;
        this.cep = cep;
    }
    //getters
    public String getRua(){return rua;}
    public String getN() {return n;}
    public String getBairro() {return bairro;}
    public String getCidade(){return cidade;}
    public String getEstado(){return estado;}
    public String getCep(){return cep;}
    
    //setters
    public void setRua(String rua){this.rua = rua;}
    public void setN(String numero) {this.n = numero;}
    public void setBairro(String bairro){this.bairro = bairro;}
    public void setCidade(String cidade){this.cidade = cidade;}
    public void setEstado (String estado){this.estado = estado;}
    public void setCep(String cep){this.cep = cep;}
    
    //método para exibir informações
    public String exibirDetalhes(){
        return "Rua: "+rua+", No: "+n+", Bairro: "+bairro+", Cidade: "+cidade+", Estado: "+estado+", CEP: "+cep;
    }
}
