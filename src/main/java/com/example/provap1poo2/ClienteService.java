package com.example.provap1poo2;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ClienteService {
    private static final String ARQUIVO_CSV = "clientes.csv";

    public void salvarCliente(Cliente cliente) throws Exception {
        // Validação Extra (3): Evitar IDs duplicados
        if (idJaCadastrado(cliente.getId())) {
            throw new Exception("O ID " + cliente.getId() + " já está em uso por outro cliente.");
        }

        // Requisito 3: Persistência em arquivo utilizando FileWriter em modo append (true)
        try (FileWriter writer = new FileWriter(ARQUIVO_CSV, true)) {
            writer.write(cliente.toCsvFormato() + "\n");
        } catch (IOException e) {
            throw new Exception("Erro ao salvar no arquivo: " + e.getMessage());
        }
    }

    private boolean idJaCadastrado(int id) {
        File arquivo = new File(ARQUIVO_CSV);
        // Se o arquivo não existe, obviamente o ID não está cadastrado
        if (!arquivo.exists()) {
            return false;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] dados = linha.split(",");
                if (dados.length > 0) {
                    try {
                        int idExistente = Integer.parseInt(dados[0].trim());
                        if (idExistente == id) {
                            return true;
                        }
                    } catch (NumberFormatException ignored) {
                        // Ignora linhas mal formatadas, se houver
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo para validação: " + e.getMessage());
        }
        return false;
    }
}