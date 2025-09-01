package negocio.basicas;

import java.time.LocalDate;

public class Funcionario extends Pessoa{
	private String funcao;
	
	public Funcionario(String nome, String cpf, LocalDate dataNascimento, Endereco endereco, Telefone telefone, String funcao) {
		super(nome, cpf, dataNascimento, endereco, telefone);
		this.funcao = funcao;
	}

	public String getFuncao() {
		return funcao;
	}

	public void setFuncao(String funcao) {
		this.funcao = funcao;
	}

	@Override
	public String toString() {
		return "\nNome: " + getNome() + "\n" + 
			   "CPF: " + getCpf() + "\n" + 
			   "Data de Nascimento: " + getDataNascimento() + "\n" + 
		       "Endereco: " + getEndereco() + "\n" + 
		       "Telefone: " + getTelefone() + "\n" + 
			   "Funcao: " + funcao;	
	}
}
