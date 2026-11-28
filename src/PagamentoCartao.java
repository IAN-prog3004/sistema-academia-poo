public class PagamentoCartao implements MetodoPagamento {
    @Override
    public boolean pagar(double valor) {
        System.out.println("Processando pagamento via cartão...");

        if (valor > 0) {
            System.out.println(
                    "Pagamento no cartão de R$ " + valor + " aprovado!"
            );
            return true;
        }

        System.out.println("Pagamento no cartão recusado!");
        return false;
    }
}
