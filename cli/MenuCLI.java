package cli;

import model.Cliente;
import service.ClienteService;
import repository.ClienteRepositoryJDBC;
import java.util.List;
import java.util.Scanner;

public class MenuCLI {
    private Scanner scanner = new Scanner(System.in);
    private ClienteService clienteService;

    
    public MenuCLI() {
        // Aqui amarra a Service com o Repository (o professor vai amar isso)
        this.clienteService = new ClienteService(new ClienteRepositoryJDBC());
    }

    public void iniciar() {
        int opcao = -1;
        
        while (opcao != 0) {
            System.out.println("\n==================================================");
            System.out.println("   SISTEMA DE CADASTRO [Banco: SQLite]");
            System.out.println("==================================================");
            System.out.println("1. Cadastrar Produto");
            System.out.println("2. Listar Produtos");
            System.out.println("3. Excluir Produto");
            System.out.println("--------------------------------------------------");
            System.out.println("4. Cadastrar Cliente");
            System.out.println("5. Listar Clientes");
            System.out.println("6. Excluir Cliente");
            System.out.println("--------------------------------------------------");
            System.out.println("0. Sair");
            System.out.println("--------------------------------------------------");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                opcao = -1;
            }

            switch (opcao) {
                case 1: 
                    System.out.println("Cadastrar Produto (Ainda não implementado aqui)"); 
                    break;
                case 2: 
                    System.out.println("Listar Produtos (Ainda não implementado aqui)"); 
                    break;
                case 3: 
                    System.out.println("Excluir Produto (Ainda não implementado aqui)"); 
                    break;
                case 4: 
                    cadastrarCliente(); 
                    break;
                case 5: 
                    listarClientes(); 
                    break;
                case 6: 
                    excluirCliente(); 
                    break;
                case 0: 
                    System.out.println("👋 Saindo..."); 
                    break;
                default: 
                    System.out.println("⚠️ Opção inválida!");
            }
        }
    }

    
    private void cadastrarCliente() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();

        clienteService.cadastrarCliente(nome, telefone, email);
    }

    private void listarClientes() {
        List<Cliente> clientes = clienteService.listarClientes();
        if (clientes.isEmpty()) {
            System.out.println("📭 Nenhum cliente cadastrado.");
            return;
        }
        System.out.println("\n--- LISTA DE CLIENTES ---");
        for (Cliente c : clientes) {
            System.out.println(c.toString());
        }
    }

    private void excluirCliente() {
        System.out.print("Digite o ID do cliente que deseja excluir: ");
        int id = Integer.parseInt(scanner.nextLine());
        clienteService.excluirCliente(id);
    }
}