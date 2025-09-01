package dados;

import negocio.basicas.*;
import java.util.ArrayList;
import java.util.List;

import com.opencsv.CSVWriter;
import java.io.FileWriter;
import java.io.IOException;

import com.opencsv.CSVReader;
import java.io.FileReader;
import com.opencsv.exceptions.CsvException;
import java.io.File;

public class RepositorioLivros {
	
	ArrayList<Livro> livros = new ArrayList<>();
	
	public void cadastrarLivro(Livro novoLivro) {
		livros.add(novoLivro);
		salvarLivros();
	}
	
	public ArrayList<Livro> getLivros() {
		return livros;
	}

	public Livro buscarPorIsbn(String isbn) {
		for (Livro l : livros) {
			if (l.getIsbn().equals(isbn)) {
				return l;
			}
		}
		return null;
	}
	
	public void excluirLivro(String isbn) {
		for (Livro l : livros) {
			if (l.getIsbn().equals(isbn)) {
				livros.remove(l);
				break;
			}
		}
		
		salvarLivros();
	}
	
	public void salvarLivros() {
	    try (CSVWriter writer = new CSVWriter(new FileWriter("livros.csv"))) {
	        for (Livro livro : livros) {
	            String[] linha = {
	                livro.getTitulo(),
	                livro.getAutor(),
	                livro.getGenero(),
	                String.valueOf(livro.getAnoPublicacao()),
	                livro.getIsbn(),
	                String.valueOf(livro.getQuantidade())
	            };
	            writer.writeNext(linha);
	        }
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}
	
	public void carregarLivros() throws IOException, CsvException {
		File arquivoCsv = new File("livros.csv");

        if (!arquivoCsv.exists()) {
            return;
        }

		
	    try (CSVReader reader = new CSVReader(new FileReader("livros.csv"))) {
			livros.clear(); 
	        List<String[]> registros = reader.readAll();
	        for (String[] registro : registros) {
	            String titulo = registro[0];
	            String autor = registro[1];
	            String genero = registro[2];
	            int anoPublicacao = Integer.parseInt(registro[3]);
	            String isbn = registro[4];
	            int quantidade = Integer.parseInt(registro[5]);
	
	            Livro livro = new Livro(titulo, autor, genero, anoPublicacao, isbn, quantidade);
	            livros.add(livro);
	        }
	    }
	}
}










	
