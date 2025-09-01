package negocio;

import dados.*;
import java.util.ArrayList;
import negocio.basicas.*;

public class GetEmprestimos {
	RepositorioEmprestimos repositorio;
	
	public GetEmprestimos(RepositorioEmprestimos repositorio) {
		this.repositorio = repositorio;
	}
	
	public ArrayList<Emprestimo> retornaEmprestimos() {
		return repositorio.getEmprestimo();
	}
	
}
