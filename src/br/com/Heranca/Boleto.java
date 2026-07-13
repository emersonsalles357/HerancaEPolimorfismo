package br.com.Heranca;


public class Boleto extends Pagamento implements Tributavel {

    public Boleto(double valor) {
        super(valor);
    }

    @Override
    public double calcularTaxa() {
        return 5.00; // Taxa fixa
    }

    @Override
    public void confirmarPagamento() {
        System.out.printf("Boleto de R$%.2f gerado com sucesso (Taxa: R$%.2f)\n",
                getValor(), calcularTaxa());
    }
}

