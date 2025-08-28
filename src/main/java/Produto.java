public abstract class Produto {
    //atributos - nome, preço, tamanho e quantidadedeestoque
    protected String nome;
    protected double preco;
    protected String tamanho;
    protected int quantEstoque;


    //construtor
    public Produto(String nome, double preco, String tamanho, int quantEstoque){
        this.nome = nome;
        this.preco = preco;
        this.tamanho = tamanho;
        this.quantEstoque = quantEstoque;
}

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public int getQuantEstoque() {
        return quantEstoque;
    }

    public void setQuantEstoque(int quantEstoque) {
        this.quantEstoque = quantEstoque;
    }

    //metodod para diminuir estoque
    public boolean diminuirEstoque(int quantidade){
        if(quantidade > 0 && quantidade <= this.quantEstoque){
            int novoEstoque = this.quantEstoque - quantidade;
                this.setQuantEstoque(novoEstoque);
                    return true;
        } else{
            System.out.println("Ero: quanidade deve ser maior que zero.");
                return false;
        }
    }
    
    //metodo para repor estoque
     public void reporEstoque(int quantidade){
         if (quantidade>0){
             int novoEstoque = this.quantEstoque = quantidade;
                this.setQuantEstoque(novoEstoque);
         } else{
            System.out.println("Erro : a quantidade deve ser maior do que zero.");
     }}
    
    //metodo para exbir detalhes
     public String exibirDetalhes(){
         return "Produto: "+nome+", Preço: "+preco+"R$, Tamanho:"+tamanho+", Estoque: "+quantEstoque;
     }
}
