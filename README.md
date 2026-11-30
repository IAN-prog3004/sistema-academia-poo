# 🏋🏻 Sistema de Academia - POO
Repositório destinado para um projeto de um sistema de academia que aborda todos os conceitos da disciplina de *Programação Orientada a Objetos (POO)* do curso de *Análise e Desenvolvimento de Sistemas*.

## 📖 Descrição do Sistema
O projeto consiste em um sistema de gerenciamento de academia desenvolvido em Java. Seu objetivo é facilitar a administração da academia por meio do cadastro e controle de alunos, funcionários, professores e planos. O sistema permite realizar operações como matrícula e cancelamento de alunos, consulta e alteração de planos, controle de presença, gerenciamento de funcionários e organização das informações dos professores.

## 🎯 Para quem o sistema é destinado
O sistema é destinado principalmente a:

- *Administradores da academia:* responsáveis pelo gerenciamento de alunos, planos e funcionários.
- *Alunos:* pessoas matriculadas que possuem informações pessoais, matrícula e plano contratado.
- *Funcionários:* profissionais que possuem cargo, salário e turno de trabalho registrados.
- *Professores:* responsáveis pelas atividades físicas e orientação dos alunos.

## 📂 Estrutura de pastas

```text
├── .idea/
├── docs/ # Pasta que contém o diagrama uml
├────────── uml_sistema_academia_poo.png
├── out/
├── src/ # Pasta que contém todos os códigos do sistema
├────────── Main.java # Classe de testes
├────────── Pessoa.java # Super classe
├────────── Aluno.java # Subclasse de Pessoa
├────────── Professor.java # Subclasse de Pessoa
├────────── Funcionario.java # Subclasse de Pessoa
├────────── Plano.java # Classe
├────────── Matricula.java # Classe
├────────── CargoFuncionario.java # Enum
├────────── EspecialidadeProfessor.java # Enum
├────────── SituacaoMatricula.java # Enum
├────────── SituacaoPagamento.java # Enum
├────────── TipoPlano.java # Enum
├────────── MetodoPagamento.java # Interface
├────────── PagamentoCartao.java # Classe que implementa MetodoPagamento
├────────── PagamentoPix.java # Classe que implementa MetodoPagamento
├────────── MatriculaInativa.java # Exception personalizada
├── .gitignore/
├── README.md/ # Arquivo de documentação do sistema
└── Recisao.iml/
```

## 📖 Diagrama de classes UML

![Diagrama de classses UML](./docs/uml_sistema_academia_poo.png)

### 👥 Equipe
- José Ian
- Claro José
- Dante Lima