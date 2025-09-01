package negocio;

import dados.*;

public class DevolucaoLivro {
	RepositorioEmprestimos repositorio;
	
	public DevolucaoLivro(RepositorioEmprestimos repositorio) {
		this.repositorio = repositorio;
	}
	
	public void devolucao(String isbn, double multa) {
		repositorio.buscarPorIsbn(isbn).getCliente().aplicarMulta(multa);
		repositorio.buscarPorIsbn(isbn).getLivro().setQuantidade(repositorio.buscarPorIsbn(isbn).getLivro().getQuantidade() + 1);
		repositorio.devolucao(isbn);
	}
}
