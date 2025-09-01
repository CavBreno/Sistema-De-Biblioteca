package dados;

import negocio.basicas.*;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

import com.opencsv.CSVWriter;
import java.io.FileWriter;
import java.io.IOException;

import com.opencsv.CSVReader;
import java.io.FileReader;
import com.opencsv.exceptions.CsvException;
import java.io.File;

public class RepositorioClientes {
	
	ArrayList<Cliente> clientes = new ArrayList<>();
	
	public void cadastrarCliente(Cliente novoCliente) {
		clientes.add(novoCliente);
		salvarClientes();
	}
	
	public ArrayList<Cliente> getClientes() {
		return clientes;
	}
	
	public Cliente buscarPorCpf(String cpf) {
		for (Cliente cliente : clientes) {
			if (cliente.getCpf().equals(cpf)) {
				return cliente;
			}
		}
		return null;
	}
	
	public void excluirCliente(String cpf) {
		for (Cliente cliente : clientes) {
			if (cliente.getCpf().equals(cpf)) {
				clientes.remove(cliente);
				break;
			}
		}
		
		salvarClientes();
	} 
	
	public void salvarClientes() {
	    try (CSVWriter writer = new CSVWriter(new FileWriter("clientes.csv"))) {
	        for (Cliente cliente : clientes) {
	            String[] linha = {
	                cliente.getNome(),
	                cliente.getCpf(),
	                String.valueOf(cliente.getDataNascimento()),
	                String.valueOf(cliente.getEndereco()),
	                String.valueOf(cliente.getTelefone()),
	                cliente.getTipoUsuario(),
	                cliente.getCurso(),
	                String.valueOf(cliente.getMulta())
	            };
	            writer.writeNext(linha);
	        }
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}
	
	public void carregarClientes() throws IOException, CsvException {
		File arquivoCsv = new File("clientes.csv");
		
		if (!arquivoCsv.exists()) {
            return;
        }
		
		try (CSVReader reader = new CSVReader(new FileReader("clientes.csv"))) {
			clientes.clear();
			List<String[]> registros = reader.readAll();
			for (String[] registro : registros) {
				String nome = registro[0];
				String cpf = registro[1];
				LocalDate dataNascimento = LocalDate.parse(registro[2]);
				Endereco endereco = Endereco.parseEndereco(registro[3]);
				Telefone telefone = Telefone.parseTelefone(registro[4]);
				String tipoUsuario = registro[5];
				String curso = registro[6];
				double multa = Double.parseDouble(registro[7]);
				
				if (tipoUsuario.equals("Estudante")) {
					Estudante cliente = new Estudante(nome, cpf, dataNascimento, endereco, telefone, "Estudante", curso, multa);	
					clientes.add(cliente);
				} else if(tipoUsuario.equals("Professor")) {
					Professor cliente = new Professor(nome, cpf, dataNascimento, endereco, telefone, "Professor", curso, multa);
					clientes.add(cliente);
				}
			}
		}
	}
	
}

















