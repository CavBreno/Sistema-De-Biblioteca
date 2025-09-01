package main;

import java.util.Scanner;

import com.opencsv.exceptions.CsvException;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import fachada.Fachada;
import negocio.basicas.*;

public class Main {

	static Scanner scanner = new Scanner(System.in);
	static Fachada fachada = new Fachada();
	
	
	public static void main(String[] args) {
		
		int opcao, opcaoSecundaria;
		
		try {
			fachada.carregarRepositorios();
		} catch (IOException | CsvException e) {
			e.printStackTrace(); 
		}
		
		do {
			menuPrincipal();
			opcao = scanner.nextInt();
			scanner.nextLine();
			
			switch(opcao) {
				case 1 -> {
					sair:
					do {
						menuLivros();
						opcaoSecundaria = scanner.nextInt();
						scanner.nextLine();
						
						switch(opcaoSecundaria) {
							case 1 -> {
								fachada.cadastrarLivro(cadastraLivro());
								System.out.println("Livro cadastrado com sucesso!\n");
								break sair;
							}
							
							case 2 -> {
								imprimeLivros();
								break sair;
							}
							
							case 3 -> {
								Emprestimo novoEmprestimo = criarEmprestimo();
								fachada.criarEmprestimo(novoEmprestimo);
								System.out.printf("Empréstimo efetuado por %d dias com sucesso!\n", fachada.getPrazo(novoEmprestimo));
								break sair;
							}
							
							case 4 -> {
								imprimeEmprestimos();
								break sair;
							}
							
							case 5 -> {
								devolucao();
								System.out.println("Devolução feita com sucesso!\n");
								break sair; 
							}
							
							case 6 -> {
								excluirLivro();
								System.out.println("Livro excluido com sucesso!");
								break sair;
							}
							
							case 7 -> System.out.println("Saindo do menu de livros...\n");
							default -> System.out.println("Digite uma entrada válida!\n");

						}
					} while(opcaoSecundaria != 7);
				}
				
				case 2 -> {
					sair:
					do {
						menuFuncionarios();
						opcaoSecundaria = scanner.nextInt();
						scanner.nextLine();
						
						switch (opcaoSecundaria) {
							case 1 -> {
								fachada.cadastrarFuncionario(cadastraFuncionario());
								System.out.println("Funcionario cadastrado com sucesso!\n");
								break sair;
							}
							
							case 2 -> {
								imprimeFuncionarios();
								break sair;
							}
							
							case 3 -> {
								fachada.demissaoFuncionario(demissao());
								System.out.println("Demissao feita com sucesso!\n");
								break sair;
							}
							
							case 4 -> System.out.println("Saindo do menu de funcionarios...\n");
							default -> System.out.println("Digite uma entrada válida!\n");
						}
						
					} while (opcaoSecundaria != 4);
				}
				
				case 3 -> {
					sair:
					do {
						menuClientes();
						opcaoSecundaria = scanner.nextInt();
						scanner.nextLine();
						
						switch (opcaoSecundaria) {
							case 1 -> {
								fachada.cadastraCliente(cadastraCliente());
								System.out.println("Cliente cadastrado com sucesso!\n");
								break sair;
							}
							
							case 2 -> {
								imprimeClientes();
								break sair;
							}
							
							case 3 -> {
								excluirCliente();
								System.out.println("Cliente excluido com sucesso!\n");
								break sair;
							}
							
							case 4 -> {
								pagamentoMulta();
								System.out.println("Multa paga com sucesso!\n");
								break sair;
							}
							
							case 5 -> System.out.println("Saindo do Menu de Clientes...\n");
							default -> System.out.println("Digite uma entrada válida!\n");
						}
						
					} while (opcaoSecundaria != 5);
				}
				
				case 4 -> {
					System.out.println("Saindo do Sistema...");
					break;
				}
				
				default -> {
					System.out.println("Digite uma opção válida!\n");
					continue;
				}
			}	
			
			try {
				fachada.salvarRepositorios();
			} catch (IOException | CsvException e) {
				e.printStackTrace(); 
			}
			 
		} while (opcao != 4);
		

		scanner.close();
	}
	
	static public void menuPrincipal() {
		System.out.println("***********************");
		System.out.println(" Sistema de Biblioteca ");
		System.out.println("***********************");
		System.out.println("[01] Livros");
		System.out.println("[02] Funcionarios");
		System.out.println("[03] Clientes");
		System.out.println("[04] Sair");
	}
	
	static public void menuLivros() {
		System.out.println("*******************");
		System.out.println(" Categoria: Livros ");
		System.out.println("*******************");
		System.out.println("[01] Cadastrar Livro");
		System.out.println("[02] Imprimir Livros");
		System.out.println("[03] Emprestar Livro");
		System.out.println("[04] Imprimir Emprestimos");
		System.out.println("[05] Devolver livro");
		System.out.println("[06] Excluir livro");
		System.out.println("[07] Voltar ao Menu Principal");
	}
	
	static public void menuFuncionarios() {
		System.out.println("*************************");
		System.out.println(" Categoria: Funcionarios ");
		System.out.println("*************************");
		System.out.println("[01] Cadastrar Funcionario");
		System.out.println("[02] Imprimir Funcionarios");
		System.out.println("[03] Demitir funcionario");
		System.out.println("[04] Voltar ao Menu Principal");
	}
	
	static public void menuClientes() {
		System.out.println("*********************");
		System.out.println(" Categoria: Clientes ");
		System.out.println("*********************");
		System.out.println("[01] Cadastrar Cliente");
		System.out.println("[02] Imprimir Clientes");
		System.out.println("[03] Excluir Cliente");
		System.out.println("[04] Pagamento de multa");
		System.out.println("[05] Voltar ao Menu Principal");
	}
	
	static public Livro cadastraLivro() {
		System.out.print("Título: ");
		String titulo = scanner.nextLine();
		
		System.out.print("Autor: ");
		String autor = scanner.nextLine();
		
		System.out.print("Genero: ");
		String genero = scanner.nextLine();
		
		System.out.print("Ano de Publicacao: ");
		int anoPublicacao = scanner.nextInt();
		scanner.nextLine();
		
		System.out.print("ISBN: ");
		String isbn = scanner.nextLine();
		
		System.out.print("Quantidade de livros: ");
		int quantidade = scanner.nextInt();
		
		Livro novoLivro = new Livro(titulo, autor, genero, anoPublicacao, isbn, quantidade);
		return novoLivro;
	}
	
	static public void imprimeLivros() {
		for (Livro livro : fachada.retornaLivros()) {
			System.out.println(livro);
		}
	}
	
	static public Funcionario cadastraFuncionario() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		System.out.print("Nome: ");
		String nome = scanner.nextLine();
		
		System.out.print("CPF: ");
		String cpf = scanner.nextLine();
		
		System.out.print("Data de nascimento (dd/mm/aaaa): ");
		String dataStr = scanner.nextLine();
		LocalDate dataNascimento = LocalDate.parse(dataStr, formatter);
		
		//Endereço
		System.out.print("Rua: ");
	    String rua = scanner.nextLine();
	
	    System.out.print("Número: ");
	    String numero = scanner.nextLine();
	
	    System.out.print("Bairro: ");
	    String bairro = scanner.nextLine();
	
	    System.out.print("Cidade: ");
	    String cidade = scanner.nextLine();
	
	    System.out.print("Estado: ");
	    String estado = scanner.nextLine();
	
	    System.out.print("CEP: ");
	    String cep = scanner.nextLine();
	
	    Endereco endereco = new Endereco(rua, numero, bairro, cidade, estado, cep);
		
	    //Telefone
		System.out.print("DDD: ");
	    String ddd = scanner.nextLine();
	
	    System.out.print("Número: ");
	    String numeroTel = scanner.nextLine();
	
	    System.out.print("Tipo (celular/fixo/comercial): ");
	    String tipo = scanner.nextLine();
	
	    Telefone telefone = new Telefone(ddd, numeroTel, tipo);
		
		System.out.print("Funcao: ");
		String funcao = scanner.nextLine();
		
		Funcionario novoFuncionario = new Funcionario(nome, cpf, dataNascimento, endereco, telefone, funcao);
		return novoFuncionario;
	}
	
	static public void imprimeFuncionarios() {
		for (Funcionario funcionario : fachada.retornaFuncionarios()) {
			System.out.println(funcionario);
		}
	}
	
	static public Cliente cadastraCliente() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		System.out.println("[01] Professor\n[02] Aluno");
		Integer tipoCliente = scanner.nextInt();
		scanner.nextLine();
		
		System.out.print("Nome: ");
		String nome = scanner.nextLine();
		
		System.out.print("CPF: ");
		String cpf = scanner.nextLine();
		
		System.out.print("Data de nascimento (dd/mm/aaaa): ");
		String dataStr = scanner.nextLine();
		LocalDate dataNascimento = LocalDate.parse(dataStr, formatter);
		
		//Endereço
		System.out.print("Rua: ");
	    String rua = scanner.nextLine();
	
	    System.out.print("Número: ");
	    String numero = scanner.nextLine();
	
	    System.out.print("Bairro: ");
	    String bairro = scanner.nextLine();
	
	    System.out.print("Cidade: ");
	    String cidade = scanner.nextLine();
	
	    System.out.print("Estado: ");
	    String estado = scanner.nextLine();
	
	    System.out.print("CEP: ");
	    String cep = scanner.nextLine();
	
	    Endereco endereco = new Endereco(rua, numero, bairro, cidade, estado, cep);
		
	    //Telefone
		System.out.print("DDD: ");
	    String ddd = scanner.nextLine();
	
	    System.out.print("Número: ");
	    String numeroTel = scanner.nextLine();
	
	    System.out.print("Tipo (celular/fixo/comercial): ");
	    String tipo = scanner.nextLine();

	    Telefone telefone = new Telefone(ddd, numeroTel, tipo);

	    //Curso
	    System.out.print("Qual curso você estuda/leciona? ");
	    String curso = scanner.nextLine();
	    
	    if (tipoCliente.equals(1)) {
	    	Professor novoProfessor = new Professor(nome, cpf, dataNascimento, endereco, telefone, "Professor", curso, 0);
	    	return novoProfessor;
	    } else if (tipoCliente.equals(2) ) {
	    	Estudante novoEstudante = new Estudante(nome, cpf, dataNascimento, endereco, telefone, "Estudante", curso, 0);
	    	return novoEstudante;
	    }
	    
	    return null;
	}
	
	static public void imprimeClientes() {
		for (Cliente cliente : fachada.retornaClientes()) {
			System.out.println(cliente);
		}
	}
	
	static public Emprestimo criarEmprestimo() {
		Cliente clienteProcurado = null;
		Livro livroProcurado = null;
		
		System.out.print("Digite o ISBN do Livro: ");
		String isbn = scanner.nextLine();
		
		System.out.print("Digite o CPF do cliente: ");
		String cpf = scanner.nextLine();
		
		for (Cliente cliente : fachada.retornaClientes()) {
			if (cliente.getCpf().equals(cpf)) {
				clienteProcurado = cliente;

			}
		}
		
		for (Livro livro : fachada.retornaLivros()) {
			if (livro.getIsbn().equals(isbn)) {
				livroProcurado = livro;
			}
		}
	
		Emprestimo novoEmprestimo = new Emprestimo(clienteProcurado, livroProcurado);
		return novoEmprestimo;
	}
	
	static public void imprimeEmprestimos() {
		for (Emprestimo emprestimo : fachada.retornaEmprestimos()) {
			System.out.println(emprestimo + "\n");
		}
	}
	
	static public void devolucao() {
		
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		System.out.print("Digite o ISBN do livro devolvido: ");
		String isbn = scanner.nextLine();
		
		//Scanner da data de devolução
		System.out.print("Digite a data de devolução (XX/XX/XXXX): ");
		String entrada = scanner.nextLine();
		LocalDate data = LocalDate.parse(entrada, formato);
		
		//Cálculo dos dias totais do empréstimo
		int diferencaDias = (int) ChronoUnit.DAYS.between(fachada.buscaEmprestimoPorIsbn(isbn).getDataDeEmprestimo(), data);
		double multa = fachada.calcularValorMulta(isbn, diferencaDias);
		
		System.out.printf("O cliente passou %d dia(s) com o livro, a multa foi de R$%.2f\n", diferencaDias, multa);

		
		fachada.devolucao(isbn, multa);
	}
	
	static public String demissao() {
		System.out.println("Digite o CPF do funcionario: ");
		String cpf = scanner.nextLine();
		
		return cpf;
	}
	
	static public void excluirCliente() {
		System.out.print("Digite o CPF do Cliente: ");
		String cpf = scanner.nextLine();
		fachada.excluirCliente(cpf);
	}
	
	static public void excluirLivro() {
		System.out.print("Digite o ISBN do livro: ");
		String isbn = scanner.nextLine();
		fachada.ExcluirLivro(isbn);
	}
	
	static public void pagamentoMulta() {
		System.out.print("Digite o CPF do Cliente: ");
		String cpf = scanner.nextLine();
		System.out.print("Digite o valor do pagamento: R$");
		double valor = scanner.nextDouble();
		
		fachada.pagamentoMulta(cpf, valor);
	}
}







