import java.time.LocalDate;

public class Matricula {
    private int id;
    private Aluno aluno;
    private Plano plano;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private double valorTotal;
    private double desconto;
    private SituacaoMatricula situacao;
    private SituacaoPagamento situacaoPagamento;

    private static final double LIMITE_DESCONTO = 30.0;

    public Matricula(int id, Aluno aluno, Plano plano,
                     double desconto) {
        if (aluno == null || plano == null) {
            throw new IllegalArgumentException("Aluno e plano são obrigatórios!");
        }

        if (desconto < 0 || desconto > LIMITE_DESCONTO) {
            throw new IllegalArgumentException(
                    "Desconto inválido! O limite máximo permitido é de " + LIMITE_DESCONTO + "%.");
        }

//        if (desconto < 0 || desconto > 100) {
//            throw new IllegalArgumentException("Desconto inválido!");
//        }

        if (plano.getValor() <= 0 ||
                plano.getDuracao() <= 0) {
            throw new IllegalArgumentException("Plano inválido!");
        }

        this.id = id;
        this.aluno = aluno;
        this.plano = plano;
        this.dataInicio = LocalDate.now();
        this.dataFim = dataInicio.plusMonths(plano.getDuracao()
        );

        this.desconto = desconto;

        double valorBruto =
                plano.getValor() * plano.getDuracao();

        this.valorTotal =
                valorBruto - (valorBruto * desconto / 100);

        this.situacao = SituacaoMatricula.PENDENTE;
        this.situacaoPagamento = SituacaoPagamento.PENDENTE;
    }

    public void realizarPagamento(MetodoPagamento metodoPagamento) {

        if (metodoPagamento == null) {
            throw new IllegalArgumentException(
                    "Método de pagamento obrigatório!"
            );
        }

        if (situacaoPagamento == SituacaoPagamento.APROVADO) {
            System.out.println("Pagamento já realizado!");
            return;
        }

        boolean aprovado = metodoPagamento.pagar(valorTotal);

        if (aprovado) {
            situacaoPagamento = SituacaoPagamento.APROVADO;

            aluno.matricular();

            situacao = SituacaoMatricula.ATIVA;

            System.out.println("Pagamento aprovado!");
            System.out.println("Matrícula ativada!");
        } else {
            situacaoPagamento = SituacaoPagamento.RECUSADO;

            System.out.println("Pagamento recusado!");
        }
    }

    public void concluir() {
        if (situacaoPagamento != SituacaoPagamento.APROVADO ||
                situacao != SituacaoMatricula.ATIVA) {
            throw new MatriculaInativa("Matrícula não está ativa!");
        }

        situacao = SituacaoMatricula.CONCLUIDA;

        System.out.println("Matrícula concluída!");
    }

    public void cancelar() {
        if (situacao == SituacaoMatricula.CANCELADA ||
                situacao == SituacaoMatricula.CONCLUIDA) {

            throw new MatriculaInativa("Matrícula não pode ser cancelada!");
        }

        situacao = SituacaoMatricula.CANCELADA;

        aluno.cancelarMatricula();

        System.out.println("Matrícula cancelada!");
    }

    public void consultar() {
        System.out.println("ID: " + id);
        System.out.println("Aluno: " + aluno.getNome());
        System.out.println("Plano: " + plano.getTipo());
        System.out.println("Início: " + dataInicio);
        System.out.println("Fim: " + dataFim);
        System.out.println("Desconto: " + desconto + "%");
        System.out.println("Total: R$ " + valorTotal);
        System.out.println("Situação: " + situacao);
        System.out.println("Pagamento: " + situacaoPagamento);
    }

    public int getId() {
        return id;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public Plano getPlano() {
        return plano;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public SituacaoMatricula getSituacao() {
        return situacao;
    }

    public SituacaoPagamento getSituacaoPagamento() {
        return situacaoPagamento;
    }
}