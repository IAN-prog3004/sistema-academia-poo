import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("--- Cadastro de Plano ---");

        System.out.print("Digite o ID do plano: ");
        int idPlano = input.nextInt();
        input.nextLine();

        System.out.print("Digite o nome do plano: ");
        System.out.println("[Semestral] [Mensal] [Anual]");
        String nomePlano = input.nextLine();

        System.out.print("Digite o valor do plano: ");
        double valor = input.nextDouble();

        System.out.print("Digite a duração em meses: ");
        int duracao = input.nextInt();
        input.nextLine();

        Plano plano = new Plano(
                idPlano, nomePlano, valor, duracao
        );

        System.out.println("\n--- Dados do Plano ---");
        System.out.println(plano);

        System.out.println("--- Cadastro de Aluno ---");

        System.out.print("Digite o ID: ");
        int id = input.nextInt();
        input.nextLine();

        System.out.print("Digite o nome: ");
        String nome = input.nextLine();

        System.out.print("Digite a idade: ");
        int idade = input.nextInt();
        input.nextLine();

        System.out.print("Digite o telefone: ");
        String telefone = input.nextLine();

        System.out.print("Digite o email: ");
        String email = input.nextLine();

        System.out.print("Digite a matrícula: ");
        String matricula = input.nextLine();

        Aluno aluno = new Aluno(
                id, nome, idade, telefone, email, matricula, plano
        );

        System.out.println("\n--- Dados do aluno ---");
        System.out.println(aluno);

        System.out.println("--- Testando matrícula ---");

        aluno.matricular();
        aluno.registraPresenca();

        aluno.cancelarMatricula();
        aluno.registraPresenca();

        System.out.println("\n--- Consultando plano do aluno ---");

        aluno.consultarPlano();
    }
}
