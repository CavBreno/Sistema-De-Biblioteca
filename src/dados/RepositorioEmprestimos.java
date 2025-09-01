package dados;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import com.opencsv.exceptions.CsvException;

import negocio.basicas.*;

public class RepositorioEmprestimos {
	ArrayList<Emprestimo> emprestimos = new ArrayList<>();
	
	public void cadastrarEmprestimo(Emprestimo novoEmprestimo) {
		emprestimos.add(novoEmprestimo);
		salvarEmprestimos();
	}
	
	public void devolucao(String isbn) {
		for (Emprestimo emprestimoAtual : emprestimos) {
			if (emprestimoAtual.getLivro().getIsbn().equals(isbn)) {
				
				//Remove o empréstimo do repositório
				emprestimos.remove(emprestimoAtual);
				break;
			}
		}
		
		salvarEmprestimos();
	}
	
	public ArrayList<Emprestimo> getEmprestimo() {
		return emprestimos;
	}
	
	public Emprestimo buscarPorIsbn(String isbn) {
		for (Emprestimo emprestimoAtual : emprestimos) {
			if (emprestimoAtual.getLivro().getIsbn().equals(isbn)) {
				return emprestimoAtual;
			}
		}		
		
		return null;
	}
	
	public void salvarEmprestimos() {
	    try (CSVWriter writer = new CSVWriter(new FileWriter("emprestimos.csv"))) {
	        for (Emprestimo emprestimo : emprestimos) {
	            String[] linha = {
	            	emprestimo.getId(),
	            	emprestimo.getCliente().toCSVString(),
	            	emprestimo.getLivro().toCSVString(),
	            	emprestimo.getDataFormatada()
	            };
	            writer.writeNext(linha);
	        }
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}
	
	public void carregarEmprestimos() throws IOException, CsvException {
		File arquivoCsv = new File("emprestimos.csv");
		
		if (!arquivoCsv.exists()) {
            return;
        }
		
		try (CSVReader reader = new CSVReader(new FileReader("emprestimos.csv"))) {
			emprestimos.clear();
			List<String[]> registros = reader.readAll();
			for (String[] registro : registros) {
				String id = (registro[0]);
				Cliente cliente = Cliente.parseCliente(registro[1]);
				Livro livro = Livro.parseLivro(registro[2]);
				
				Emprestimo emprestimo = new Emprestimo(id, cliente, livro);
				emprestimos.add(emprestimo);
			}
		}
	}
	
}