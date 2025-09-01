package negocio;

import dados.RepositorioLivros;
import negocio.basicas.*;

public class CadastraLivros {
	private RepositorioLivros repositorio;
	
	public CadastraLivros(RepositorioLivros repositorio) {
		this.repositorio = repositorio;
	}
	
	public void cadastrarLivro(Livro livro) {
		repositorio.cadastrarLivro(livro);
	}
	
}
