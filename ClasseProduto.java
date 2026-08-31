public abstract class ClasseProduto {
    private String nome, codigoSKU;
    private double preco;
    private int qntEstoque;
    public ClasseProduto(String nome, String codigoSKU, double preco, int qntEstoque) {
        this.nome = nome;
        this.codigoSKU = codigoSKU;
        this.preco = preco;
        this.qntEstoque = qntEstoque;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getCodigoSKU() {
        return codigoSKU;
    }
    public void setCodigoSKU(String codigoSKU) {
        this.codigoSKU = codigoSKU;
    }
    public double getPreco() {
        return preco;
    }
    public void setPreco(double preco) {
        if(preco > 0){
            this.preco = preco;
        }
    }
    public int getQntEstoque() {
        return qntEstoque;
    }
    public void setQntEstoque(int qntEstoque) {
        if(qntEstoque > 0){
            this.qntEstoque = qntEstoque;
        }else{
            System.out.println("\n-------------------\n");
            System.out.println("Erro quantidade menor que 0!!!");
            System.out.println("\n-------------------\n");
        }
    }
    public abstract double calcularPrecoFinal();
    public void baixarEstoque(int qnt){
        if(qnt > getQntEstoque()){
            System.out.println("Quantidade maior do que a do estoque " + getQntEstoque());
        }else{
            setQntEstoque(getQntEstoque() - qnt);
        }
    }
}
