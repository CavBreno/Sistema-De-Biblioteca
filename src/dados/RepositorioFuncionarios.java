package dados;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import com.opencsv.exceptions.CsvException;

import negocio.basicas.*;

public class RepositorioFuncionarios {
	ArrayList<Funcionario> funcionarios = new ArrayList<>();
	
	public void cadastrarFuncionario(Funcionario novoFuncionario) {
		funcionarios.add(novoFuncionario);
		salvarFuncionarios();
	}
	
	public void demissaoFuncionario(String cpf) {
		for (Funcionario funcionario : funcionarios) {
			if (funcionario.getCpf().equals(cpf) ) {
				funcionarios.remove(funcionario);
				break;
			}
		}
		
		salvarFuncionarios();
	} 
	
	public ArrayList<Funcionario> getFuncionarios() {
		return funcionarios;
	}
	
	public void salvarFuncionarios() {
	    try (CSVWriter writer = new CSVWriter(new FileWriter("funcionarios.csv"))) {
	        for (Funcionario funcionario : funcionarios) {
	            String[] linha = {
	                funcionario.getNome(),
	                funcionario.getCpf(),
	                String.valueOf(funcionario.getDataNascimento()) ,
	                String.valueOf(funcionario.getEndereco()),
	                String.valueOf(funcionario.getTelefone()),
	                funcionario.getFuncao()
	            };
	            writer.writeNext(linha);
	        }
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}
	
	public void carregarFuncionarios() throws IOException, CsvException {
		File arquivoCsv = new File("funcionarios.csv");
		
		if (!arquivoCsv.exists()) {
            return;
        }
		
		try (CSVReader reader = new CSVReader(new FileReader("funcionarios.csv"))) {
			funcionarios.clear();
			List<String[]> registros = reader.readAll();
			for (String[] registro : registros) {
				String nome = registro[0];
				String cpf = registro[1];
				LocalDate dataNascimento = LocalDate.parse(registro[2]);
				Endereco endereco = Endereco.parseEndereco(registro[3]);
				Telefone telefone = Telefone.parseTelefone(registro[4]);
				String funcao = registro[5];
				
				Funcionario funcionario = new Funcionario(nome, cpf, dataNascimento, endereco, telefone, funcao);
				funcionarios.add(funcionario);
			}
		}
	}
	
}
