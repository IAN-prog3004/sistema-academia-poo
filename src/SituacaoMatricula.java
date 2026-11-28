public enum SituacaoMatricula {
    ATIVA(1),
    CONCLUIDA(2),
    CANCELADA(3);

    private final int valor;

    SituacaoMatricula(int valor) {
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }
}