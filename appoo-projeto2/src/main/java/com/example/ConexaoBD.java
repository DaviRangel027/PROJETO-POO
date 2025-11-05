package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexaoBD {

    private static final String URL = "jdbc:h2:./projeto_appoo";
    private static final String USUARIO = "sa";
    private static final String SENHA = "sa";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.h2.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("Driver H2 não encontrado!");
            e.printStackTrace();
            throw new SQLException("Driver H2 não encontrado", e);
        }
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }

    public static void criarTabelas() {
        String sqlProduto = "CREATE TABLE IF NOT EXISTS Produto (" +
                            "id INT AUTO_INCREMENT PRIMARY KEY, " +
                            "nome VARCHAR(255) NOT NULL" +
                            ");";
        
        String sqlCategoria = "CREATE TABLE IF NOT EXISTS Categoria (" +
                                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                                "nome VARCHAR(255) NOT NULL" +
                                ");";

        String sqlMarca = "CREATE TABLE IF NOT EXISTS Marca (" +
                          "id INT AUTO_INCREMENT PRIMARY KEY, " +
                          "nome VARCHAR(255) NOT NULL" +
                          ");";

        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            stmt.execute(sqlProduto);
            stmt.execute(sqlCategoria);
            stmt.execute(sqlMarca);
        } catch (SQLException e) {
            System.err.println("Erro ao criar tabelas!");
            e.printStackTrace();
        }
    }
}