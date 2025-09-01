package negocio;

import dados.RepositorioLivros;

public class ExcluirLivro {
	RepositorioLivros repositorio;

	public ExcluirLivro(RepositorioLivros repositorio) {
		this.repositorio = repositorio;
	}
	
	public void excluirLivro(String isbn) {
		repositorio.excluirLivro(isbn);
	}
}
