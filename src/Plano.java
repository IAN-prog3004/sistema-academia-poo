public class Plano {
    private int idPlano;
    private TipoPlano tipo;
    private double valor;
    private int duracao;
    private boolean planoAtivo;

    public Plano(int idPlano, TipoPlano tipoPlano, double valor, int duracao) {
        this.idPlano = idPlano;
        this.tipo = tipoPlano;
        this.valor = valor;
        this.duracao = duracao;
        this.planoAtivo = true;
    }

    public int getIdPlano() {
        return idPlano;
    }

    public void setIdPlano(int idPlano) {
        this.idPlano = idPlano;
    }

    public TipoPlano getTipo() {
        return tipo;
    }

    public void setTipo(TipoPlano tipo) {
        this.tipo = tipo;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public void ativarPlano() {
        planoAtivo = true;
        System.out.println("Plano ativado!");
    }

    public void cancelarPlano() {
        planoAtivo = false;
        System.out.println("Plano cancelado!");
    }

    public void consultarPlano() {
        System.out.println("Tipo: " + getTipo());
        System.out.println("Valor: R$ " + valor);
        System.out.println("Duração: " + duracao + " meses");
        System.out.println("Ativo: " + planoAtivo);
    }

    public void alterarValor(double novoValor) {
        this.valor = novoValor;
        System.out.println("Valor alterado!");
    }

    @Override
    public String toString() {
        return "ID do Plano: " + idPlano +
                "\nTipo: " + getTipo() +
                "\nValor: R$ " + valor +
                "\nDuração: " + duracao + " meses" +
                "\nPlano ativo: " + planoAtivo + "\n";
    }
}