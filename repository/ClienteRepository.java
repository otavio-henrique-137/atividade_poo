package repository;

import model.Cliente;
import java.util.List;

public interface ClienteRepository {
    void cadastrar(Cliente cliente);
    List<Cliente> listarTodos();
    void excluir(int id);
}