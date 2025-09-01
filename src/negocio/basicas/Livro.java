package negocio.basicas;

import java.util.Objects;

public class Livro {
	private String titulo;
	private String autor;
	private String genero;
	private int anoPublicacao;
	private String isbn;
	private int quantidade;
	
	public Livro() {};
	
	public Livro(String titulo, String autor, String genero, int anoPublicacao, String isbn, int quantidade) {
		this.titulo = titulo;
		this.autor = autor;
		this.genero = genero;
		this.anoPublicacao = anoPublicacao;
		this.isbn = isbn;
		this.quantidade = quantidade;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public int getAnoPublicacao() {
		return anoPublicacao;
	}

	public void setAnoPublicacao(int anoPublicacao) {
		this.anoPublicacao = anoPublicacao;
	}

	public String getIsbn() {
		return isbn;
	}

	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}
	
	public int getQuantidade() {
		return quantidade;
	}
	
	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}

	@Override
	public int hashCode() {
		return Objects.hash(isbn);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Livro other = (Livro) obj;
		return isbn == other.isbn;
	}

	@Override
	public String toString() {
		return "\nTítulo: " + titulo + "\n" +
			   "Autor: " + autor + "\n" +
			   "Gênero: " + genero + "\n" +
			   "Ano de Publicacao: " + anoPublicacao + "\n" + 
			   "ISBN: " + isbn + "\n" +
			   "Quantidade de livros disponíveis: " + quantidade + "\n";
	}

	public String toCSVString() {
	    return String.join(",",
	        this.getTitulo(),
	        this.getAutor(),
	        this.getGenero(),
	        String.valueOf(this.getAnoPublicacao()),
	        this.getIsbn(),
	        String.valueOf(this.getQuantidade())
	    );
	}

	public static Livro parseLivro(String livroCSV) {
	    String[] partes = livroCSV.split(",");
	    
	    if (partes.length < 6) {
	        throw new IllegalArgumentException("String de entrada inválida. São esperados 6 campos: Titulo,Autor,Genero,Ano,ISBN,Quantidade.");
	    }
	    
	    try {
	        String titulo = partes[0].trim();
	        String autor = partes[1].trim();
	        String genero = partes[2].trim();
	        
	        int anoPublicacao = Integer.parseInt(partes[3].trim());
	        String isbn = partes[4].trim();
	        int quantidade = Integer.parseInt(partes[5].trim());
	        
	        return new Livro(titulo, autor, genero, anoPublicacao, isbn, quantidade);
	        
	    } catch (NumberFormatException e) {
	        throw new IllegalArgumentException("Erro ao converter ano ou quantidade. Verifique se são números válidos.", e);
	    }
	}
	
}
