package br.com.Heranca;

import java.util.ArrayList;
import java.util.List;

public class Principal {
    public static void main(String[] args) {
        // Criando uma lista polimórfica de pagamentos
        List<Pagamento> pagamentos = new ArrayList<>();

        pagamentos.add(new CartaoDeCredito(250.00));
        pagamentos.add(new Boleto(500.00));
        pagamentos.add(new Pix(300.00));


        for (Pagamento p : pagamentos) {
            p.confirmarPagamento();
        }
    }
}
