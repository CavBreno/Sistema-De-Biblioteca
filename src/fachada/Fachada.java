package fachada;

import negocio.*;
import negocio.basicas.*;

import java.io.IOException;
import java.util.ArrayList;

import com.opencsv.exceptions.CsvException;

import dados.*;

public class Fachada {
	private RepositorioLivros repositorioLivros;
	private RepositorioFuncionarios repositorioFuncionarios;
	private RepositorioClientes repositorioClientes;
	private RepositorioEmprestimos repositorioEmprestimos;
	
	private CadastraLivros cadastroLivros;
	private CadastraFuncionarios cadastroFuncionarios;
	private CadastraCliente cadastroClientes;
	
	private GetLivros imprimeLivros;
	private GetFuncionarios retornaFuncionarios;
	private GetClientes retornaClientes;
	
	private EmprestarLivro emprestimo;
	private GetEmprestimos retornaEmprestimos;
	private DevolucaoLivro devolucao;
	private BuscaPorIsbn buscaPorIsbn;
	private CalcularValorMulta calcularValorMulta;
	private DemissaoFuncionario demissaoFuncionario;
	private ExcluirCliente excluirCliente;
	private ExcluirLivro excluirLivro;
	private CarregarRepositorios funcoesRepositorios;

	public Fachada() {
		repositorioLivros = new RepositorioLivros();
		repositorioFuncionarios = new RepositorioFuncionarios();
		repositorioClientes = new RepositorioClientes();
		repositorioEmprestimos = new RepositorioEmprestimos();
		
		cadastroLivros = new CadastraLivros(repositorioLivros);
		cadastroFuncionarios = new CadastraFuncionarios(repositorioFuncionarios);
		cadastroClientes = new CadastraCliente(repositorioClientes);
		
		imprimeLivros = new GetLivros(repositorioLivros);
		retornaFuncionarios = new GetFuncionarios(repositorioFuncionarios);
		retornaClientes = new GetClientes(repositorioClientes);
		retornaEmprestimos = new GetEmprestimos(repositorioEmprestimos);
	
		emprestimo = new EmprestarLivro(repositorioLivros, repositorioEmprestimos, repositorioClientes);
		devolucao = new DevolucaoLivro(repositorioEmprestimos);
		buscaPorIsbn = new BuscaPorIsbn(repositorioLivros, repositorioEmprestimos);
		calcularValorMulta = new CalcularValorMulta();
		demissaoFuncionario = new DemissaoFuncionario(repositorioFuncionarios);
		excluirCliente = new ExcluirCliente(repositorioClientes);
		excluirLivro = new ExcluirLivro(repositorioLivros);
		funcoesRepositorios = new CarregarRepositorios(repositorioLivros, repositorioClientes, repositorioFuncionarios, repositorioEmprestimos);
	}
	
	public void carregarRepositorios() throws IOException, CsvException{
		funcoesRepositorios.carregarRepositorios();
	}
	
	public void salvarRepositorios() throws IOException, CsvException{
		funcoesRepositorios.salvarRepositorios();
	}
	
	public void cadastrarLivro(Livro livro) {
		cadastroLivros.cadastrarLivro(livro);
	}
	
	public ArrayList<Livro> retornaLivros() {
		return imprimeLivros.retornaLivros();
	}
	
	public void cadastrarFuncionario(Funcionario novoFuncionario) {
		cadastroFuncionarios.cadastrarFuncionario(novoFuncionario);
	}
	
	public ArrayList<Funcionario> retornaFuncionarios() {
		return retornaFuncionarios.retornaFuncionarios();
	}
	
	public void cadastraCliente(Cliente novoCliente) {
		cadastroClientes.cadastrarCliente(novoCliente);
	}
	
	public ArrayList<Cliente> retornaClientes() {
		return retornaClientes.retornaClientes();
	}

	public void criarEmprestimo(Emprestimo novoEmprestimo) {
		emprestimo.criarEmprestimo(novoEmprestimo);
	}
	
	public ArrayList<Emprestimo> retornaEmprestimos() {
		return retornaEmprestimos.retornaEmprestimos();
	}
	
	public void devolucao(String isbn, double multa) {
		devolucao.devolucao(isbn, multa);
	}

	public Livro buscaPorIsbn(String isbn) {
		return buscaPorIsbn.buscaPorIsbn(isbn);
	}
	
	public Emprestimo buscaEmprestimoPorIsbn(String isbn) {
		return buscaPorIsbn.buscaEmprestimoPorIsbn(isbn);
	}
	
	public double calcularValorMulta(String isbn, int dias) {
		Cliente c1 = buscaPorIsbn.buscaEmprestimoPorIsbn(isbn).getCliente();
		return calcularValorMulta.valorMulta(c1, dias);
	}
	
	public void demissaoFuncionario(String cpf) {
		demissaoFuncionario.demissaoFuncionario(cpf);
	}
	
	public void excluirCliente(String cpf) {
		excluirCliente.excluirCliente(cpf);
	}
	
	public void ExcluirLivro(String isbn) {
		excluirLivro.excluirLivro(isbn);
	}
	
	public void pagamentoMulta(String cpf, double valor) {
		repositorioClientes.buscarPorCpf(cpf).pagamentoMulta(valor);
	}
	
	public int getPrazo(Emprestimo novoEmprestimo) {
		return emprestimo.getPrazo(novoEmprestimo);
	}
}




