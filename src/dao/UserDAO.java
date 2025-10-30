package dao;

import model.User;
import java.sql.*;
import dao.ConnectionFactory;

public class UserDAO {
    public void cadastrar(User user) {
        String sql = "INSERT INTO users (nome, email) VALUES (?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, user.getNome());
            stmt.setString(2, user.getEmail());
            stmt.executeUpdate();
            System.out.println("✅ Usuário cadastrado!");
        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar usuário: " + e.getMessage());
        }
    }
}
