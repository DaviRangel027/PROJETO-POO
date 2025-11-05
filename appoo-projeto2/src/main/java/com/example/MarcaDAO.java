package com.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class MarcaDAO {

    
    public static String cadastrar(String nome) {
        String sql = "INSERT INTO Marca (nome) VALUES (?)";
        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, nome);
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows > 0) {
                try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        int idGerado = generatedKeys.getInt(1);
                        return "Marca cadastrada com sucesso! ID: " + idGerado; 
                    } else {
                        return "Marca cadastrada com sucesso! (Não foi possível obter o ID)."; 
                    }
                }
            } else {
                return "Cadastro da marca falhou."; 
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "Erro ao cadastrar marca: " + e.getMessage(); 
        }
    }

    
    public static String excluirPorId(int id) {
        String sql = "DELETE FROM Marca WHERE id = ?";
        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows > 0) {
                return "Marca ID " + id + " excluída com sucesso."; 
            } else {
                return "Nenhuma marca encontrada com o ID " + id + "."; 
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "Erro ao excluir marca: " + e.getMessage(); 
        }
    }

    
    public static String exibirPorId(int id) {
        String sql = "SELECT id, nome FROM Marca WHERE id = ?";
        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return "ID " + rs.getInt("id") + " => " + rs.getString("nome"); 
            } else {
                return "Nenhuma marca encontrada com o ID " + id + "."; 
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "Erro ao exibir marca por ID: " + e.getMessage(); 
        }
    }

    
    public static String alterar(int id, String novoNome) {
        String sql = "UPDATE Marca SET nome = ? WHERE id = ?";
        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, novoNome);
            pstmt.setInt(2, id);
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows > 0) {
                return "Marca ID " + id + " alterada com sucesso."; 
            } else {
                return "Nenhuma marca encontrada com o ID " + id + "."; 
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "Erro ao alterar marca: " + e.getMessage(); 
        }
    }

    
    public static String exibirTodos() {
        String sql = "SELECT id, nome FROM Marca";
        StringBuilder sb = new StringBuilder(); 

        try (Connection conn = ConexaoBD.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            boolean encontrou = false;
            while (rs.next()) {
                if (!encontrou) {
                    sb.append("--- Lista de Marcas ---\n"); 
                    encontrou = true;
                }
                sb.append("ID ").append(rs.getInt("id"))
                  .append(" => ").append(rs.getString("nome")).append("\n"); 
            }
            if (!encontrou) {
                sb.append("Nenhuma marca cadastrada."); 
            }
            return sb.toString(); 
        } catch (SQLException e) {
            e.printStackTrace();
            return "Erro ao exibir todas as marcas: " + e.getMessage(); 
        }
    }
}