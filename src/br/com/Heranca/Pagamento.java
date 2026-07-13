package br.com.Heranca;

public abstract class Pagamento {
    private double valor;

    public Pagamento(double valor) {
        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }

    // Método abstrato: cada subclasse terá sua própria forma de confirmar
    public abstract void confirmarPagamento();
}