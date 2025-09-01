package negocio;

import java.util.ArrayList;
import dados.*;
import negocio.basicas.Funcionario;

public class GetFuncionarios {
	RepositorioFuncionarios repositorio;
	
	public GetFuncionarios(RepositorioFuncionarios repositorio) {
		this.repositorio = repositorio;
	}
	
	public ArrayList<Funcionario> retornaFuncionarios() {
		return repositorio.getFuncionarios();
	}
}
