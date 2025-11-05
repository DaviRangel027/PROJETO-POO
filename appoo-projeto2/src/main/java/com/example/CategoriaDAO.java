package com.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CategoriaDAO {

    
    public static String cadastrar(String nome) {
        String sql = "INSERT INTO Categoria (nome) VALUES (?)";
        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, nome);
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows > 0) {
                try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        int idGerado = generatedKeys.getInt(1);
                        return "Categoria cadastrada com sucesso! ID: " + idGerado; 
                    } else {
                        return "Categoria cadastrada com sucesso! (Não foi possível obter o ID)."; 
                    }
                }
            } else {
                return "Cadastro da categoria falhou."; 
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "Erro ao cadastrar categoria: " + e.getMessage(); 
        }
    }

    
    public static String excluirPorId(int id) {
        String sql = "DELETE FROM Categoria WHERE id = ?";
        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows > 0) {
                return "Categoria ID " + id + " excluída com sucesso."; 
            } else {
                return "Nenhuma categoria encontrada com o ID " + id + "."; 
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "Erro ao excluir categoria: " + e.getMessage(); 
        }
    }

    
    public static String exibirPorId(int id) {
        String sql = "SELECT id, nome FROM Categoria WHERE id = ?";
        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return "ID " + rs.getInt("id") + " => " + rs.getString("nome"); 
            } else {
                return "Nenhuma categoria encontrada com o ID " + id + "."; 
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "Erro ao exibir categoria por ID: " + e.getMessage(); 
        }
    }

    
    public static String alterar(int id, String novoNome) {
        String sql = "UPDATE Categoria SET nome = ? WHERE id = ?";
        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, novoNome);
            pstmt.setInt(2, id);
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows > 0) {
                return "Categoria ID " + id + " alterada com sucesso.";
            } else {
                return "Nenhuma categoria encontrada com o ID " + id + "."; 
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "Erro ao alterar categoria: " + e.getMessage(); 
        }
    }

  
    public static String exibirTodos() {
        String sql = "SELECT id, nome FROM Categoria";
        StringBuilder sb = new StringBuilder(); 

        try (Connection conn = ConexaoBD.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            boolean encontrou = false;
            while (rs.next()) {
                if (!encontrou) {
                    sb.append("--- Lista de Categorias ---\n"); 
                    encontrou = true;
                }
                sb.append("ID ").append(rs.getInt("id"))
                  .append(" => ").append(rs.getString("nome")).append("\n"); 
            }
            if (!encontrou) {
                sb.append("Nenhuma categoria cadastrada."); 
            }
            return sb.toString(); 
        } catch (SQLException e) {
            e.printStackTrace();
            return "Erro ao exibir todas as categorias: " + e.getMessage(); 
        }
    }
}