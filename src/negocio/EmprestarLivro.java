package negocio;
import dados.*;
import negocio.basicas.*;

public class EmprestarLivro {
	RepositorioLivros repositorioLivro;
	RepositorioEmprestimos repositorioEmprestimo;
	RepositorioClientes repositorioClientes;
	
	public EmprestarLivro(RepositorioLivros repositorioLivro, RepositorioEmprestimos repositorioEmprestimo, RepositorioClientes repositorioClientes) {
		this.repositorioLivro = repositorioLivro;
		this.repositorioEmprestimo = repositorioEmprestimo;
		this.repositorioClientes = repositorioClientes;
	}
	
	public void criarEmprestimo(Emprestimo novoEmprestimo) {	
		repositorioEmprestimo.cadastrarEmprestimo(novoEmprestimo);
		
		//Retira 1 livro da lista de disponíveis
		novoEmprestimo.getLivro().setQuantidade(novoEmprestimo.getLivro().getQuantidade() - 1);
	}
	
	public int getPrazo(Emprestimo novoEmprestimo) {
		int prazo;
		if (novoEmprestimo.getCliente() instanceof Estudante) {
		    Estudante e = (Estudante) novoEmprestimo.getCliente();
		    prazo = e.getPrazoDevolucao();
		    return prazo;
		} else if (novoEmprestimo.getCliente() instanceof Professor) {
		    Professor p = (Professor) novoEmprestimo.getCliente();
		    prazo = p.getPrazoDevolucao();
		    return prazo;
		}
		
		return 1;
	}
	
}
