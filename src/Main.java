void main() {
    Scanner sc = new Scanner(System.in);
            int opcao;
            do {
                System.out.println("\n===== SISTEMA DA ACADEMIA =====");

                System.out.println("1 - Aluno");
                System.out.println("2 - Funcionário");
                System.out.println("3 - Professor");
                System.out.println("0 - Sair");

                System.out.print("\nEscolha o que deseja testar: ");
                opcao = sc.nextInt();
                sc.nextLine();

                switch (opcao) {

                    case 1:
                        cadastrarAluno(sc);
                        break;

                    case 2:
                        cadastrarFuncionario(sc);
                        break;

                    case 3:
                        cadastrarProfessor(sc);
                        break;

                    case 0:
                        System.out.println("Encerrando sistema...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } while (opcao != 0);
        }

        // =================================
        // CADASTRO DE ALUNO
        // =================================

        public static void cadastrarAluno(Scanner sc) {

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
              idPlano, tipoPlano, valor, duracao);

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

        }

        // =================================
        // CADASTRO DE FUNCIONÁRIO
        // =================================

        public static void cadastrarFuncionario(Scanner sc) {

            System.out.println("\n--- Cadastro de Funcionário ---");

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

            System.out.println("\n--- Cargos ---");
            System.out.println("1 - Professor");
            System.out.println("2 - Administrador");
            System.out.println("3 - Dono");

            System.out.print("Escolha o cargo: ");
            int opcaoCargo = sc.nextInt();
            sc.nextLine();

            CargoFuncionario cargo;

            switch (opcaoCargo) {
                case 1:
                    cargo = CargoFuncionario.PROFESSOR;
                    break;
                case 2:
                    cargo = CargoFuncionario.ADMINISTRADOR;
                    break;
                case 3:
                    cargo = CargoFuncionario.DONO;
                    break;
                default:
                    System.out.println("Cargo inválido!");
                    return;
            }

            System.out.print("Digite o salário: ");
            double salario = sc.nextDouble();
            sc.nextLine();

            System.out.print("Digite o turno: ");
            String turno = sc.nextLine();

            try {

                Funcionario funcionario = new Funcionario(
                        id, nome, idade, telefone, email,
                        cargo.name(), salario, turno
                );

                System.out.println("\n--- Funcionário cadastrado ---");
                System.out.println(funcionario);

                System.out.println("--- Testando funcionalidades ---");

                funcionario.consultarCargo();
                funcionario.consultarSalario();
                funcionario.consultarTurno();

                funcionario.registrarPonto();

                funcionario.demitir();

                funcionario.registrarPonto();

            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        // =================================
        // CADASTRO DE PROFESSOR
        // =================================

        public static void cadastrarProfessor(Scanner sc) {

            System.out.println("\n--- Cadastro de Professor ---");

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

            System.out.print("Digite o CREF: ");
            String cref = sc.nextLine();

            System.out.println("\n--- Especialidades ---");

            for (EspecialidadeProfessor e :
                    EspecialidadeProfessor.values()) {

                System.out.println(e.getCodigo() + " - " + e);
            }

            System.out.print("Escolha a especialidade: ");
            int opcaoEspecialidade = sc.nextInt();
            sc.nextLine();

            EspecialidadeProfessor especialidade = null;

            for (EspecialidadeProfessor e :
                    EspecialidadeProfessor.values()) {

                if (e.getCodigo() == opcaoEspecialidade) {
                    especialidade = e;
                    break;
                }
            }

            if (especialidade == null) {
                System.out.println("Especialidade inválida!");
                return;
            }

            System.out.print("Digite o horário: ");
            String horario = sc.nextLine();

            Professor professor = new Professor(
                    id, nome, idade, telefone, email,
                    cref, especialidade.name(), horario
            );

            System.out.println("\n--- Professor cadastrado ---");
            System.out.println(professor);

            System.out.println("--- Testando funcionalidades ---");

            professor.consultarEspecialidade();
            professor.consultarHorario();

            professor.orientarAluno();

            professor.desativarProfessor();

            professor.orientarAluno();

            professor.ativarProfessor();

            professor.orientarAluno();
        }




//    System.out.println("--- Cadastro de Plano ---");
//
//    System.out.println("Escolha um plano:");
//    System.out.println("1 - Diário (R$ 15,00)");
//    System.out.println("2 - Mensal (R$ 100,00)");
//    System.out.println("3 - Semestral (R$ 500,00)");
//    System.out.println("4 - Anual (R$ 900,00)");
//
//    System.out.print("Digite a opção desejada: ");
//    int opcao = sc.nextInt();
//    sc.nextLine();
//
//    TipoPlano tipoPlano = null;
//
//    switch (opcao) {
//        case 1:
//            tipoPlano = TipoPlano.DIARIO;
//            break;
//        case 2:
//            tipoPlano = TipoPlano.MENSAL;
//            break;
//        case 3:
//            tipoPlano = TipoPlano.SEMESTRAL;
//            break;
//        case 4:
//            tipoPlano = TipoPlano.ANUAL;
//            break;
//        default:
//            System.out.println("Opção inválida!");
//            return;
//    }
//
//    int idPlano = tipoPlano.getIdPlano();
//    double valor = tipoPlano.getValor();
//    int duracao = tipoPlano.getDuracao();
//
//    Plano plano = new Plano(
//            idPlano, tipoPlano, valor, duracao
//    );
//
//    System.out.println("\n--- Dados do Plano ---");
//    System.out.println(plano);
//
//    System.out.println("--- Cadastro de Aluno ---");
//
//    System.out.print("Digite o ID: ");
//    int id = sc.nextInt();
//    sc.nextLine();
//
//    System.out.print("Digite o nome: ");
//    String nome = sc.nextLine();
//
//    System.out.print("Digite a idade: ");
//    int idade = sc.nextInt();
//    sc.nextLine();
//
//    System.out.print("Digite o telefone: ");
//    String telefone = sc.nextLine();
//
//    System.out.print("Digite o email: ");
//    String email = sc.nextLine();
//
//    System.out.print("Digite a matrícula: ");
//    String matricula = sc.nextLine();
//
//    Aluno aluno = new Aluno(
//            id, nome, idade, telefone, email, matricula, plano
//    );
//
//    System.out.println("\n--- Dados do aluno ---");
//    System.out.println(aluno);
//
//    System.out.println("--- Realizando matrícula ---");
//
//    System.out.print("Digite o desconto (%): ");
//    double desconto = sc.nextDouble();
//
//    try {
//        Matricula matricula1 = new Matricula(
//                1, aluno, plano, desconto
//        );
//
//        System.out.println("\nMatrícula realizada com sucesso!");
//
//        matricula1.consultar();
//
//        System.out.println("\n--- Forma de Pagamento ---");
//
//        System.out.println("1 - PIX");
//        System.out.println("2 - Cartão");
//
//        System.out.print("Escolha a forma de pagamento: ");
//        MetodoPagamento pagamento = null;
//
//        while (pagamento == null) {
//
//            System.out.println("1 - PIX");
//            System.out.println("2 - Cartão");
//
//            System.out.print("Escolha a forma de pagamento: ");
//            int opcaoPagamento = sc.nextInt();
//
//            switch (opcaoPagamento) {
//
//                case 1:
//                    pagamento = new PagamentoPix();
//                    break;
//
//                case 2:
//                    pagamento = new PagamentoCartao();
//                    break;
//
//                default:
//                    System.out.println("Forma de pagamento inválida!");
//                    System.out.println("Tente novamente.\n");
//            }
//        }
//
//        matricula1.realizarPagamento(pagamento);
//
//        System.out.println("\n--- Testando presença ---");
//        aluno.registraPresenca();
//
//        System.out.println("\n--- Consultando plano do aluno ---");
//        aluno.consultarPlano();
//
//    } catch (IllegalArgumentException e) {
//        System.out.println("\nOperação impedida pelo sistema!");
//        System.out.println("Motivo: " + e.getMessage());
//    }


//        Matricula matricula1 = new Matricula(1, aluno, plano, duracao);
//        try {
//            matricula1.cancelar();
//            matricula1.concluir();
//        } catch (MatriculaInativa matriculaInativa) {
//            System.out.println("Matricula inativa!");
//        }
