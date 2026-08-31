public class ClasseProdutoDigital extends ClasseProduto {
    private double tamanhoMB;
    public ClasseProdutoDigital(String nome, String codigoSKU, double preco, int qntEstoque, double tamanhoMB) {
        super(nome, codigoSKU, preco, qntEstoque);
        this.tamanhoMB = tamanhoMB;
    }
    public double getTamanhoMB() {
        return tamanhoMB;
    }
    public void setTamanhoMB(double tamanhoMB) {
        this.tamanhoMB = tamanhoMB;
    }
    @Override
    public double calcularPrecoFinal() {
        if(getTamanhoMB() > 5000){
            double valor = getPreco() * 1.05;
            return valor;
        }else{
            return getPreco();
        }
    }

}
