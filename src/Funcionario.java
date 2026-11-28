public class Funcionario extends Pessoa {
    private String cargo;
    private double salario;
    private String turno;
    private boolean funcionarioAtivo;

    public Funcionario(int id, String nome, int idade, String telefone, String email,
                       String cargo, double salario, String turno) {
        super(id, nome, idade, telefone, email);
        this.cargo = cargo;
        this.salario = salario;
        this.turno = turno;
        this.funcionarioAtivo = true;
    }

    public void consultarCargo() {
        System.out.println("Cargo: " + cargo);
    }

    public void alterarCargo(String novoCargo) {
        this.cargo = novoCargo;
        System.out.println("Cargo alterado!");
    }

    public void consultarSalario() {
        System.out.println("Salário: R$ " + salario);
    }

    public void alterarSalario(double novoSalario) {
        this.salario = novoSalario;
        System.out.println("Salário alterado!");
    }

    public void consultarTurno() {
        System.out.println("Turno: " + turno);
    }

    public void alterarTurno(String novoTurno) {
        this.turno = novoTurno;
        System.out.println("Turno alterado!");
    }

    public void demitir() {
        funcionarioAtivo = false;
        System.out.println("Funcionário desligado!");
    }

    public void registrarPonto() {
        if (funcionarioAtivo) {
            System.out.println("Ponto registrado!");
        } else {
            System.out.println("Funcionário inativo!");
        }
    }
    public void ativarFuncionario() {
        funcionarioAtivo = true;
        System.out.println("Funcionário reativado!");
    }

    @Override
    public String toString() {
        return "ID: " + getId() +
                "\nFuncionário: " + getNome() +
                "\nIdade: " + getIdade() +
                "\nTelefone: " + getTelefone() +
                "\nEmail: " + getEmail() +
                "\nCargo: " + cargo +
                "\nSalário: R$ " + salario +
                "\nTurno: " + turno +
                "\nFuncionário ativo: " + funcionarioAtivo + "\n";
    }
}