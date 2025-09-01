package negocio;

import dados.*;

public class DemissaoFuncionario {
	RepositorioFuncionarios repositorio;
	
	public DemissaoFuncionario(RepositorioFuncionarios repositorio) {
		this.repositorio = repositorio;
	}
	
	public void demissaoFuncionario(String cpf) {
		repositorio.demissaoFuncionario(cpf);
	}
}
