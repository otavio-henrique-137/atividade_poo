package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexao {
    
  
    private static final String URL = "jdbc:sqlite:estoque.db";

    public static Connection conectar() {
        try {
            
            return DriverManager.getConnection(URL);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao conectar ao banco: " + e.getMessage());
        }
    }

  
    public static void inicializarBanco() {
        String sqlProduto = "CREATE TABLE IF NOT EXISTS produtos (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nome TEXT NOT NULL, " +
                "preco REAL NOT NULL)";

        String sqlCliente = "CREATE TABLE IF NOT EXISTS clientes (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nome TEXT NOT NULL, " +
                "telefone TEXT, " +
                "email TEXT)";

        
        try (Connection conn = conectar(); Statement stmt = conn.createStatement()) {
            stmt.execute(sqlProduto);
            stmt.execute(sqlCliente);
            System.out.println("✅ Banco de dados conectado e tabelas prontas!");
        } catch (SQLException e) {
            System.out.println("❌ Erro ao criar tabelas: " + e.getMessage());
        }
    }
}