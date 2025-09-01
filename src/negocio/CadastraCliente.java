package negocio;

import dados.*;
import negocio.basicas.Cliente;

public class CadastraCliente {
	RepositorioClientes repositorio;
	
	public CadastraCliente(RepositorioClientes repositorio) {
		this.repositorio = repositorio;
	}
	
	public void cadastrarCliente(Cliente novoCliente) {
		repositorio.cadastrarCliente(novoCliente);
	}
}
