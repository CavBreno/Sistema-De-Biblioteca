package negocio;

import java.util.ArrayList;
import dados.*;
import negocio.basicas.Cliente;

public class GetClientes {
	RepositorioClientes repositorio;
	
	public GetClientes(RepositorioClientes repositorio) {
		this.repositorio = repositorio;
	}
	
	public ArrayList<Cliente> retornaClientes() {
		return repositorio.getClientes();
	}
}
