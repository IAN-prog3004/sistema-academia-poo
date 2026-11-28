public class PagamentoCartao implements MetodoPagamento {
    @Override
    public boolean pagar(double valor) {
        System.out.println("Pagamento via cartão de R$ " + valor + " realizado!");
        return true;
    }
}
