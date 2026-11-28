public enum TipoPlano {
    DIARIO(1, 15.00, 1),
    MENSAL(2, 100.00, 1),
    SEMESTRAL(3, 500.00, 6),
    ANUAL(4, 900.00, 12);

    private final int idPlano;
    private final double valor;
    private final int duracao;

    TipoPlano(int idPlano, double valor, int duracao) {
        this.idPlano = idPlano;
        this.valor = valor;
        this.duracao = duracao;
    }

    public int getIdPlano() {
        return idPlano;
    }

    public double getValor() {
        return valor;
    }

    public int getDuracao() {
        return duracao;
    }
}