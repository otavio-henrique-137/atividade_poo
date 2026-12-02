package service;

import model.Cliente;
import repository.ClienteRepository;
import java.util.List;

public class ClienteService {
    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public void cadastrarCliente(String nome, String telefone, String email) {
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("❌ O nome não pode ser vazio.");
            return;
        }
        Cliente novoCliente = new Cliente(nome, telefone, email);
        clienteRepository.cadastrar(novoCliente);
    }

    public List<Cliente> listarClientes() {
        return clienteRepository.listarTodos();
    }

    public void excluirCliente(int id) {
        clienteRepository.excluir(id);
    }
}