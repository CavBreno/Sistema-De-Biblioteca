package negocio.basicas;

public class Endereco {
	private String rua;
	private String numero;
	private String bairro;
	private String cidade;
	private String estado;
	private String cep;
	
	public Endereco(String rua, String numero, String bairro, String cidade, String estado, String cep) {
		this.rua = rua;
		this.numero = numero;
		this.bairro = bairro;
		this.cidade = cidade;
		this.estado = estado;
		this.cep = cep;
	}

	public String getRua() {
		return rua;
	}

	public void setRua(String rua) {
		this.rua = rua;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getBairro() {
		return bairro;
	}

	public void setBairro(String bairro) {
		this.bairro = bairro;
	}

	public String getCidade() {
		return cidade;
	}

	public void setCidade(String cidade) {
		this.cidade = cidade;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getCep() {
		return cep;
	}

	public void setCep(String cep) {
		this.cep = cep;
	}
	
	@Override
	public String toString() {
        return String.join("|", rua, numero, bairro, cidade, estado, cep);
    }
	
	public static Endereco parseEndereco(String enderecoStr) {
        String[] partes = enderecoStr.split("\\|");

        if (partes.length == 6) {
            String rua = partes[0].trim();
            String numero = partes[1].trim();
            String bairro = partes[2].trim();
            String cidade = partes[3].trim();
            String estado = partes[4].trim();
            String cep = partes[5].trim();
            
            return new Endereco(rua, numero, bairro, cidade, estado, cep);
        } else {
            throw new IllegalArgumentException("Formato de endereço inválido. Esperado: rua|numero|bairro|cidade|estado|cep. Recebido: '" + enderecoStr + "'");
        }
    }
}