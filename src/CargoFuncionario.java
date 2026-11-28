public enum CargoFuncionario {
    PROFESSOR(1),
    ADMINISTRADOR(2),
    DONO(3);
    
    private final int codigo;

    CargoFuncionario(int codigo) {
        this.codigo = codigo;
    }

    public int getCodigo() {
        return codigo;
    }
}