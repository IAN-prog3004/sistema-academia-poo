public class Professor extends Pessoa {
    private String cref;
    private String especialidade;
    private String horario;
    private boolean professorAtivo;

    public Professor(int id, String nome, int idade, String telefone, String email,
                     String cref, String especialidade,
                     String horario) {
        super(id, nome, idade, telefone, email);
        this.cref = cref;
        this.especialidade = especialidade;
        this.horario = horario;
        this.professorAtivo = true;
    }

    public void consultarEspecialidade() {
        System.out.println("Especialidade: " + especialidade);
    }

    public void alterarEspecialidade(String novaEspecialidade) {
        this.especialidade = novaEspecialidade;
        System.out.println("Especialidade alterada!");
    }

    public void consultarHorario() {
        System.out.println("Horário: " + horario);
    }

    public void alterarHorario(String novoHorario) {
        this.horario = novoHorario;
        System.out.println("Horário alterado!");
    }

    public void orientarAluno() {
        if (professorAtivo) {
            System.out.println("Professor orientando aluno!");
        } else {
            System.out.println("Professor inativo!");
        }
    }

    public void desativarProfessor() {
        professorAtivo = false;
        System.out.println("Professor desativado!");
    }

    public void ativarProfessor() {
        professorAtivo = true;
        System.out.println("Professor ativado!");
    }

    @Override
    public String toString() {
        return "ID: " + getId() +
                "\nProfessor: " + getNome() +
                "\nIdade: " + getIdade() +
                "\nTelefone: " + getTelefone() +
                "\nEmail: " + getEmail() +
                "\nCREF: " + cref +
                "\nEspecialidade: " + especialidade +
                "\nHorário: " + horario +
                "\nProfessor ativo: " + professorAtivo + "\n";
    }
}

