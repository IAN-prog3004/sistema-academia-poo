public enum SituacaoMatricula {
    PENDENTE(1),
    ATIVA(2),
    CONCLUIDA(3),
    CANCELADA(4);

    private final int valor;

    SituacaoMatricula(int valor) {
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }
}