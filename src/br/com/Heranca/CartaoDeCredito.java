package br.com.Heranca;


public class CartaoDeCredito extends Pagamento implements Tributavel {

    public CartaoDeCredito(double valor) {
        super(valor);
    }

    @Override
    public double calcularTaxa() {
        return getValor() * 0.03; // 3% de taxa
    }

    @Override
    public void confirmarPagamento() {
        System.out.printf("Pagamento de R$%.2f confirmado no Cartão de Crédito (Taxa: R$%.2f)\n",
                getValor(), calcularTaxa());
    }
}



