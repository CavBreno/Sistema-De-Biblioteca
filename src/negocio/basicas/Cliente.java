package negocio.basicas;

import java.time.LocalDate;
import java.util.Objects;

public abstract class Cliente extends Pessoa{
	private String tipoUsuario;
	private String curso;
	private double multa;

	public Cliente(String nome, String cpf, LocalDate dataNascimento, Endereco endereco, Telefone telefone, String tipoUsuario, String curso, double multa) {
		super(nome, cpf, dataNascimento, endereco, telefone);
		this.tipoUsuario = tipoUsuario;
		this.curso = curso;
		this.multa = multa;
	}

	public double getMulta() {
		return multa;
	}

	public void aplicarMulta(double valor) {
		multa += valor;
	}
	
	public String getCurso() {
		return curso;
	}

	public String getTipoUsuario() {
		return tipoUsuario;
	}

	@Override
	public String toString() {
		return "\nNome: " + getNome() + "\n" +
			   "CPF: " + getCpf() + "\n" + 
			   "Tipo de Usuario: " + getTipoUsuario() + "\n" +  
			   "Data de Nascimento: " + getDataNascimento() + "\n" + 
		       "Endereco: " + getEndereco() + "\n" + 
		       "Telefone: " + getTelefone() + "\n" + 
			   "Multas: R$" + getMulta();			   
	}

	public String toCSVString() {
	    return String.join(",",
	        this.getNome(),
	        this.getCpf(),
	        this.getDataNascimento().toString(),
	        this.getEndereco().toString(), 
	        this.getTelefone().toString(), 
	        this.getTipoUsuario(),
	        this.getCurso(),
	        String.valueOf(this.getMulta())
	    );
	}
	
	public void pagamentoMulta(double valor) {
		this.multa -= valor;
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(getCpf());
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Cliente other = (Cliente) obj;
		return Objects.equals(getCpf(), other.getCpf());
	}

	public static Cliente parseCliente(String clienteCSV) {
	    String[] partes = clienteCSV.split(",");
	    
	    if (partes.length < 8) {
	        throw new IllegalArgumentException("String de entrada inválida. São esperados 8 campos.");
	    }
	    
	    String nome = partes[0].trim();
	    String cpf = partes[1].trim();
	    LocalDate dataNascimento = LocalDate.parse(partes[2].trim());
	    
	    Endereco endereco = Endereco.parseEndereco(partes[3].trim());
	    Telefone telefone = Telefone.parseTelefone(partes[4].trim());
	    
	    String tipoUsuario = partes[5].trim();
	    String curso = partes[6].trim();
	    double multa = Double.parseDouble(partes[7].trim());
	    
	    if ("Estudante".equalsIgnoreCase(tipoUsuario)) {
	        return new Estudante(nome, cpf, dataNascimento, endereco, telefone, tipoUsuario, curso, multa);
	    } else if ("Professor".equalsIgnoreCase(tipoUsuario)) {
	        return new Professor(nome, cpf, dataNascimento, endereco, telefone, tipoUsuario, curso, multa);
	    } else {
	        throw new IllegalArgumentException("Tipo de usuário desconhecido: " + tipoUsuario);
	    }
	}
}
