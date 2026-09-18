# Sistema de Biblioteca

Sistema de gerenciamento de biblioteca desenvolvido em Java, aplicando os conceitos da disciplina de Programação Orientada a Objetos (POO), no 2º período do curso.

O sistema roda via terminal e permite cadastrar, listar, emprestar e devolver livros, cadastrar e demitir funcionários, e cadastrar, excluir e cobrar multas de clientes (alunos e professores). Todos os dados são persistidos em arquivos CSV.

## Funcionalidades

**Livros**
- Cadastrar livro
- Listar livros
- Emprestar livro
- Listar empréstimos
- Devolver livro (com cálculo automático de multa por atraso)
- Excluir livro

**Funcionários**
- Cadastrar funcionário
- Listar funcionários
- Demitir funcionário

**Clientes**
- Cadastrar cliente (Estudante ou Professor)
- Listar clientes
- Excluir cliente
- Pagamento de multa

## Regras de negócio

- Estudantes têm prazo de devolução de 15 dias e podem ter até 5 empréstimos simultâneos; multa de R$0,50 por dia de atraso além do prazo.
- Professores têm prazo de devolução de 30 dias e podem ter até 6 empréstimos simultâneos; multa de R$0,50 por dia de atraso além do prazo.
- A quantidade de exemplares disponíveis de um livro é atualizada automaticamente a cada empréstimo e devolução.
- Cada cliente e cada livro são identificados de forma única por CPF e ISBN, respectivamente.

## Arquitetura

O projeto segue uma arquitetura em camadas, com o padrão Fachada centralizando o acesso às regras de negócio:

```
src/
├── main/
│   └── Main.java              # Interface de terminal (menus e interação com o usuário)
├── fachada/
│   └── Fachada.java           # Ponto único de acesso às operações do sistema
├── negocio/
│   ├── basicas/                # Entidades do domínio
│   │   ├── Pessoa.java         # Classe abstrata base (nome, CPF, endereço, telefone)
│   │   ├── Cliente.java        # Classe abstrata base para usuários da biblioteca
│   │   ├── Estudante.java      # Cliente do tipo estudante
│   │   ├── Professor.java      # Cliente do tipo professor
│   │   ├── Funcionario.java    # Funcionário da biblioteca
│   │   ├── Livro.java          # Livro do acervo
│   │   ├── Emprestimo.java     # Registro de empréstimo
│   │   ├── Endereco.java       # Endereço de uma pessoa
│   │   └── Telefone.java       # Telefone de uma pessoa
│   ├── CadastraLivros.java, CadastraCliente.java, CadastraFuncionarios.java
│   ├── EmprestarLivro.java, DevolucaoLivro.java, BuscaPorIsbn.java
│   ├── CalcularValorMulta.java, DemissaoFuncionario.java
│   ├── ExcluirCliente.java, ExcluirLivro.java
│   ├── GetLivros.java, GetClientes.java, GetFuncionarios.java, GetEmprestimos.java
│   └── CarregarRepositorios.java   # Carrega e salva os repositórios em CSV
└── dados/
    ├── RepositorioLivros.java
    ├── RepositorioClientes.java
    ├── RepositorioFuncionarios.java
    └── RepositorioEmprestimos.java
```

Essa organização reflete os princípios de POO trabalhados na disciplina: herança (`Pessoa` → `Cliente`/`Funcionario`; `Cliente` → `Estudante`/`Professor`), abstração, encapsulamento e separação de responsabilidades entre camadas (interface, negócio e dados).

## Persistência de dados

Os dados são salvos automaticamente em arquivos CSV na raiz do projeto, gerados e lidos a cada operação:

- `livros.csv`
- `clientes.csv`
- `funcionarios.csv`
- `emprestimos.csv`

Esses arquivos são criados automaticamente na primeira execução, caso ainda não existam.

## Requisitos

- JDK 21 ou superior
- [OpenCSV 5.12.0](https://mvnrepository.com/artifact/com.opencsv/opencsv/5.12.0)
- [Apache Commons Lang3 3.14.0](https://mvnrepository.com/artifact/org.apache.commons/commons-lang3/3.14.0)

> O projeto foi criado no Eclipse e referencia essas bibliotecas por caminho local (`.classpath`). Ao importar em outra máquina, é necessário baixar os `.jar` acima e adicioná-los ao Build Path do projeto (ou configurar um gerenciador de dependências como Maven/Gradle).

## Como executar

### Pelo Eclipse

1. Importe o projeto como "Existing Projects into Workspace".
2. Baixe os `.jar` do OpenCSV e do Commons Lang3 e adicione-os ao Build Path (Project → Properties → Java Build Path → Libraries → Add External JARs).
3. Execute a classe `main.Main`.

### Pela linha de comando

```bash
javac -cp ".:opencsv-5.12.0.jar:commons-lang3-3.14.0.jar" -d bin $(find src -name "*.java")
java -cp "bin:opencsv-5.12.0.jar:commons-lang3-3.14.0.jar" main.Main
```

> No Windows, substitua `:` por `;` nos classpaths.

## Instituição

Projeto acadêmico desenvolvido para a disciplina de Programação Orientada a Objetos.
