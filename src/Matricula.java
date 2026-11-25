import java.time.LocalDate;
public class Matricula {

    private int id;
    private Aluno aluno;
    private Plano plano;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private double valorTotal;
    private double desconto;
    private String situacao;

    public Matricula(int id, Aluno aluno, Plano plano,
                     double desconto) {

        if (aluno == null || plano == null) {
            throw new IllegalArgumentException("Aluno e plano são obrigatórios!");
        }

        if (desconto < 0 || desconto > 100) {
            throw new IllegalArgumentException("Desconto inválido!");
        }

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

        this.situacao = "ATIVA";
    }

    public void concluir() {
        if (!situacao.equals("ATIVA")) {
            System.out.println("Matrícula não está ativa!");
            return;
        }

        situacao = "CONCLUIDA";
        System.out.println("Matrícula concluída!");
    }

    public void cancelar() {
        if (!situacao.equals("ATIVA")) {
            System.out.println("Matrícula não está ativa!");
            return;
        }

        situacao = "CANCELADA";
        System.out.println("Matrícula cancelada!");
    }

    public void consultar() {
        System.out.println("ID: " + id);
        System.out.println("Aluno: " + aluno.getNome());
        System.out.println("Plano: " + plano.getNome());
        System.out.println("Início: " + dataInicio);
        System.out.println("Fim: " + dataFim);
        System.out.println("Desconto: " + desconto + "%");
        System.out.println("Total: R$ " + valorTotal);
        System.out.println("Situação: " + situacao);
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

    public String getSituacao() {
        return situacao;
    }
}

