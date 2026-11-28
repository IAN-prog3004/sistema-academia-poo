public enum EspecialidadeProfessor {
    MUSCULACAO(1),
    TREINAMENTO_FUNCIONAL(2),
    AVALIACAO_FISICA(3),
    ALONGAMENTO(4),
    GINASTICA(5),
    PILATES(6),
    SPINNING(7),
    NATACAO(8);

    private final int codigo;

    EspecialidadeProfessor(int codigo) {
        this.codigo = codigo;
    }

    public int getCodigo() {
        return codigo;
    }
}