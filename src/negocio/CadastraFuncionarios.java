package negocio;

import dados.RepositorioFuncionarios;
import negocio.basicas.*;

public class CadastraFuncionarios {
	private RepositorioFuncionarios repositorioFuncionarios;
	
	public CadastraFuncionarios(RepositorioFuncionarios repositorioFuncionarios) {
		this.repositorioFuncionarios = repositorioFuncionarios;
	}
	
	public void cadastrarFuncionario(Funcionario novoFuncionario) {
		repositorioFuncionarios.cadastrarFuncionario(novoFuncionario);
	}
}
