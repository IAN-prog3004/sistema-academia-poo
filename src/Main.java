void main() {
    Scanner sc = new Scanner(System.in);

    System.out.println("--- Cadastro de Plano ---");

    System.out.println("Escolha um plano:");
    System.out.println("1 - Diário (R$ 15,00)");
    System.out.println("2 - Mensal (R$ 100,00)");
    System.out.println("3 - Semestral (R$ 500,00)");
    System.out.println("4 - Anual (R$ 900,00)");

    System.out.print("Digite a opção desejada: ");
    int opcao = sc.nextInt();
    sc.nextLine();

    TipoPlano tipoPlano = null;

    switch (opcao) {
        case 1:
            tipoPlano = TipoPlano.DIARIO;
            break;
        case 2:
            tipoPlano = TipoPlano.MENSAL;
            break;
        case 3:
            tipoPlano = TipoPlano.SEMESTRAL;
            break;
        case 4:
            tipoPlano = TipoPlano.ANUAL;
            break;
        default:
            System.out.println("Opção inválida!");
            return;
    }

    int idPlano = tipoPlano.getIdPlano();
    double valor = tipoPlano.getValor();
    int duracao = tipoPlano.getDuracao();

    Plano plano = new Plano(
            idPlano, tipoPlano, valor, duracao
    );

    System.out.println("\n--- Dados do Plano ---");
    System.out.println(plano);

    System.out.println("--- Cadastro de Aluno ---");

    System.out.print("Digite o ID: ");
    int id = sc.nextInt();
    sc.nextLine();

    System.out.print("Digite o nome: ");
    String nome = sc.nextLine();

    System.out.print("Digite a idade: ");
    int idade = sc.nextInt();
    sc.nextLine();

    System.out.print("Digite o telefone: ");
    String telefone = sc.nextLine();

    System.out.print("Digite o email: ");
    String email = sc.nextLine();

    System.out.print("Digite a matrícula: ");
    String matricula = sc.nextLine();

    Aluno aluno = new Aluno(
            id, nome, idade, telefone, email, matricula, plano
    );

    System.out.println("\n--- Dados do aluno ---");
    System.out.println(aluno);

    System.out.println("--- Realizando matrícula ---");

    System.out.print("Digite o desconto (%): ");
    double desconto = sc.nextDouble();

    try {
        Matricula matricula1 = new Matricula(
                1, aluno, plano, desconto
        );

        System.out.println("\nMatrícula realizada com sucesso!");

        matricula1.consultar();

        System.out.println("\n--- Forma de Pagamento ---");

        System.out.println("1 - PIX");
        System.out.println("2 - Cartão");

        System.out.print("Escolha a forma de pagamento: ");
        MetodoPagamento pagamento = null;

        while (pagamento == null) {

            System.out.println("1 - PIX");
            System.out.println("2 - Cartão");

            System.out.print("Escolha a forma de pagamento: ");
            int opcaoPagamento = sc.nextInt();

            switch (opcaoPagamento) {

                case 1:
                    pagamento = new PagamentoPix();
                    break;

                case 2:
                    pagamento = new PagamentoCartao();
                    break;

                default:
                    System.out.println("Forma de pagamento inválida!");
                    System.out.println("Tente novamente.\n");
            }
        }

        matricula1.realizarPagamento(pagamento);

        System.out.println("\n--- Testando presença ---");
        aluno.registraPresenca();

        System.out.println("\n--- Consultando plano do aluno ---");
        aluno.consultarPlano();

    } catch (IllegalArgumentException e) {
        System.out.println("\nOperação impedida pelo sistema!");
        System.out.println("Motivo: " + e.getMessage());
    }


//        Matricula matricula1 = new Matricula(1, aluno, plano, duracao);
//        try {
//            matricula1.cancelar();
//            matricula1.concluir();
//        } catch (MatriculaInativa matriculaInativa) {
//            System.out.println("Matricula inativa!");
//        }
}