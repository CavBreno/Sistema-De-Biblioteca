package negocio.basicas;

import java.time.LocalDate;

public class Professor extends Cliente {
	private int maxEmprestimosSimultaneos;
	private int prazoDevolucao;
	
	public Professor(String nome, String cpf, LocalDate dataNascimento, Endereco endereco, Telefone telefone, String tipoUsuario, String curso, double multa) {
		super(nome, cpf, dataNascimento, endereco, telefone, tipoUsuario, curso, multa);
		this.maxEmprestimosSimultaneos = 6;
		this.prazoDevolucao = 30;
	}

	public int getMaxEmprestimosSimultaneos() {
		return maxEmprestimosSimultaneos;
	}

	public void setMaxEmprestimosSimultaneos(int maxEmprestimosSimultaneos) {
		this.maxEmprestimosSimultaneos = maxEmprestimosSimultaneos;
	}

	public int getPrazoDevolucao() {
		return prazoDevolucao;
	}

	public void setPrazoDevolucao(int prazoDevolucao) {
		this.prazoDevolucao = prazoDevolucao;
	}
	
	@Override
	public String toString() {
		return super.toString() + 
				"\nTipo: Professor";
	}
}
