import java.util.ArrayList;

public class ClassePedido{
    private ArrayList<ClasseProduto> pedidos = new ArrayList<>();
    public void adicionarProduto(ClasseProduto p, int qnt){
        if(qnt <= p.getQntEstoque()){
            p.baixarEstoque(qnt);
            pedidos.add(p);
        }else{
            System.out.println("Quantidade maior do que em estoque");
        }
    }
    public double calcularTotal(){
        double valorFinal = 0;
        for (ClasseProduto p : pedidos) {
            valorFinal = valorFinal + p.calcularPrecoFinal();
        }
        return valorFinal;
    }
    public double aplicarCupom(String codigo){
        double valorTotal = calcularTotal();
        if(codigo.equals("DESC10")){
            valorTotal = valorTotal -  (valorTotal * 0.1);
            return valorTotal;
        }else{
            System.out.println("cupom invalido");
            return valorTotal;
        }
    }
}
