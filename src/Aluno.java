public class Aluno extends Pessoa {
    private String matricula;
    private Plano plano;
    private boolean matriculaAtiva;

    public Aluno(int id, String nome, int idade, String telefone, String email, String matricula, Plano plano
                 ) {
        super(id, nome, idade, telefone, email);
        this.matricula = matricula;
        this.plano = plano;
        this.matriculaAtiva = false;
    }

    public void matricular() {
        matriculaAtiva = true;
        System.out.println("Matrícula realizada!");
    }

    public void cancelarMatricula() {
        matriculaAtiva = false;
        System.out.println("Matrícula cancelada!");
    }

    public void consultarPlano() {
        System.out.println("Plano: " + plano.getNome());
        System.out.println("Valor: R$ " + plano.getValor());
    }

    public void alterarPlano(Plano novoPlano) {
        this.plano = novoPlano;
        System.out.println("Plano alterado!");
    }

    public void registraPresenca() {
        if (matriculaAtiva) {
            System.out.println("Presença registrada!");
        } else {
            System.out.println("Matrícula inativa!");
        }
    }

    @Override
    public String toString() {
        return "ID: " + getId() +
                "\nAluno: " + getNome() +
                "\nIdade: " + getIdade() +
                "\nTelefone: " + getTelefone() +
                "\nMatrícula: " + matricula +
                "\nPlano: " + plano.getNome() +
                "\nEmail: " + getEmail() +
                "\nMatrícula ativa: " + matriculaAtiva + "\n";
    }
}


