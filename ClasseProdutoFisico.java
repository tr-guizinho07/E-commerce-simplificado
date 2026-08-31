public class ClasseProdutoFisico extends ClasseProduto {
    private double peso, frete;
    public ClasseProdutoFisico(String nome, String codigoSKU, double preco, int qntEstoque, double peso) {
        super(nome, codigoSKU, preco, qntEstoque);
        this.peso = peso;
        calcularFrete();
    }
    public double getPeso() {
        return peso;
    }
    public void setPeso(double peso) {
        this.peso = peso;
    }
    public double getFrete() {
        return frete;
    }
    public void setFrete(double frete) {
        this.frete = frete;
    }
    public void calcularFrete(){
        setFrete(getPeso() * 2.5);
    }
    @Override
    public double calcularPrecoFinal() {
        double valor = getFrete() + getPreco();
        return valor;
    }
}
