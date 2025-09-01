package negocio;

import java.io.IOException;

import com.opencsv.exceptions.CsvException;

import dados.*;

public class CarregarRepositorios {
	RepositorioLivros repositorioLivros;
	RepositorioClientes repositorioClientes;
	RepositorioFuncionarios repositorioFuncionarios;
	RepositorioEmprestimos repositorioEmprestimos;
	
	public CarregarRepositorios(RepositorioLivros repositorioLivros, RepositorioClientes repositorioClientes, RepositorioFuncionarios repositorioFuncionarios, RepositorioEmprestimos repositorioEmprestimos) {
		this.repositorioLivros = repositorioLivros;
		this.repositorioClientes = repositorioClientes;
		this.repositorioFuncionarios = repositorioFuncionarios;
		this.repositorioEmprestimos = repositorioEmprestimos;
	}
	
	public void carregarRepositorios() throws IOException, CsvException{
		repositorioLivros.carregarLivros();
		repositorioClientes.carregarClientes();
		repositorioFuncionarios.carregarFuncionarios();
		repositorioEmprestimos.carregarEmprestimos();
	}
	
	public void salvarRepositorios() throws IOException, CsvException{
		repositorioLivros.salvarLivros();
		repositorioClientes.salvarClientes();
		repositorioFuncionarios.salvarFuncionarios();
		repositorioEmprestimos.salvarEmprestimos();
	}
}
