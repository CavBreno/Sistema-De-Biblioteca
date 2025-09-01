package negocio;

import negocio.basicas.Livro;
import java.util.ArrayList;

import dados.*;

public class GetLivros {
	RepositorioLivros repositorio;
	
	public GetLivros(RepositorioLivros repositorio) {
		this.repositorio = repositorio;
	}
	
	public ArrayList<Livro> retornaLivros() {
		return repositorio.getLivros();
	}
}
