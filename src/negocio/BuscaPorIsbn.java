package negocio;

import dados.*;
import negocio.basicas.*;

public class BuscaPorIsbn {
	RepositorioLivros repositorio;
	RepositorioEmprestimos repositorioEmprestimos;
	
	public BuscaPorIsbn(RepositorioLivros repositorio, RepositorioEmprestimos repositorioEmprestimos) {
		this.repositorio = repositorio;
		this.repositorioEmprestimos = repositorioEmprestimos;
	}
	
	public Livro buscaPorIsbn(String isbn) {
		return repositorio.buscarPorIsbn(isbn);
	}
	
	public Emprestimo buscaEmprestimoPorIsbn(String isbn) {
		return repositorioEmprestimos.buscarPorIsbn(isbn);
	}

}
