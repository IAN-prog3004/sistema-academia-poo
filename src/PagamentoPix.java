public class PagamentoPix implements MetodoPagamento {
    @Override
    public boolean pagar(double valor) {
        System.out.println("Processando pagamento via PIX...");

        if (valor > 0) {
            System.out.println(
                    "Pagamento PIX de R$ " + valor + " aprovado!"
            );
            return true;
        }

        System.out.println("Pagamento PIX recusado!");
        return false;
    }
}
