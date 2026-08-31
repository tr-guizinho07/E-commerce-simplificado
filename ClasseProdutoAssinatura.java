public class ClasseProdutoAssinatura extends ClasseProduto implements InterfaceCancelavel {
    private int periodicidadeMeses;
    public ClasseProdutoAssinatura(String nome, String codigoSKU, double preco, int qntEstoque,int periodicidadeMeses) {
        super(nome, codigoSKU, preco, qntEstoque);
        this.periodicidadeMeses = periodicidadeMeses;
    }
    public int getPeriodicidadeMeses() {
        return periodicidadeMeses;
    }
    public void setPeriodicidadeMeses(int periodicidadeMeses) {
        this.periodicidadeMeses = periodicidadeMeses;
    }
    @Override
    public double calcularPrecoFinal() {
        if(getPeriodicidadeMeses() == 6){
            double valor = getPreco() - (getPreco() * 0.1);
            return valor;
        }else if(getPeriodicidadeMeses() == 12){
            double valor = getPreco() - (getPreco() * 0.2);
            return valor;
        }else{
            return getPreco();
        }
    }
    
}
