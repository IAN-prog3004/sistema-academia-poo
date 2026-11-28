public class PagamentoPix implements MetodoPagamento {
    @Override
    public boolean pagar(double valor) {
        System.out.println("Pagamento via PIX de R$ " + valor + " realizado!");
        return true;
    }
}
