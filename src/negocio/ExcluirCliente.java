package negocio;

import dados.*;

public class ExcluirCliente {
	RepositorioClientes repositorio;
	
	public ExcluirCliente(RepositorioClientes repositorio) {
		this.repositorio = repositorio;
	}
	
	public void excluirCliente(String cpf) {
		repositorio.excluirCliente(cpf);
	}
}
