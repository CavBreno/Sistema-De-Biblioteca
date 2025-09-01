package negocio.basicas;

public class Telefone {
	private String ddd;
	private String numero;
	private String tipo;
	
	public Telefone(String ddd, String numero, String tipo) {
		this.ddd = ddd;
		this.numero = numero;
		this.tipo = tipo;
	}

	public String getDdd() {
		return ddd;
	}

	public void setDdd(String ddd) {
		this.ddd = ddd;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	
	@Override
	public String toString() {
        return "(" + ddd + ") " + numero + " [" + tipo + "]";
    }
	
	public static Telefone parseTelefone(String telefoneStr) {
        // Supondo que a string tenha o formato: "(DDD) número [tipo]"
        // Exemplo: "(11) 98765-4321 [Celular]"
        
        // Remover parênteses e colchetes
        telefoneStr = telefoneStr.replace("(", "").replace(")", "").replace("[", "").replace("]", "");
        
        // Separar os componentes
        String[] partes = telefoneStr.split(" ");
        
        if (partes.length == 3) {
            String ddd = partes[0].trim();
            String numero = partes[1].trim();
            String tipo = partes[2].trim();
            
            // Criar e retornar o objeto Telefone
            return new Telefone(ddd, numero, tipo);
        } else {
            throw new IllegalArgumentException("Formato de telefone inválido. Esperado: (DDD) numero [tipo]");
        }
    }
}
