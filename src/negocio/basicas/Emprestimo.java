package negocio.basicas;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class Emprestimo {
	private String id;
	private Cliente cliente;
	private Livro livro;
	private LocalDate dataDeEmprestimo;
	
	DateTimeFormatter formatoBR = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	String dataFormatada;
	Random random = new Random();
	
	public Emprestimo(Cliente cliente, Livro livro) {
		this.id = String.format("%05d", random.nextInt(100000));
		this.cliente = cliente;
		this.livro = livro;
		this.dataDeEmprestimo = LocalDate.now();
		this.dataFormatada = this.dataDeEmprestimo.format(formatoBR);
	}
	
	public Emprestimo(String id, Cliente cliente, Livro livro) {
		this.id = id;
		this.cliente = cliente;
		this.livro = livro;
		this.dataDeEmprestimo = LocalDate.now();
		this.dataFormatada = this.dataDeEmprestimo.format(formatoBR);
	}

	public String getId() {
		return id;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public Livro getLivro() {
		return livro;
	}

	public void setLivro(Livro livro) {
		this.livro = livro;
	}

	public LocalDate getDataDeEmprestimo() {
		return dataDeEmprestimo;
	}

	public void setDataDeEmprestimo(LocalDate dataDeEmprestimo) {
		this.dataDeEmprestimo = dataDeEmprestimo;
	}

	public DateTimeFormatter getFormatoBR() {
		return formatoBR;
	}

	public void setFormatoBR(DateTimeFormatter formatoBR) {
		this.formatoBR = formatoBR;
	}

	public String getDataFormatada() {
		return dataFormatada;
	}

	public void setDataFormatada(String dataFormatada) {
		this.dataFormatada = dataFormatada;
	}

	@Override
	public String toString() {
		return "\nID: " + id + "\n" + 
			   "Cliente: " + cliente.getNome() + "\n" +
			   "Livro: " +  livro.getTitulo() + "\n" +
			   "Data de Emprestimo: " + dataFormatada;
	}
}
