package dao;

import model.Sala;
import java.sql.*;
import dao.ConnectionFactory;
public class SalaDAO {
    public void cadastrar(Sala sala) {
        String sql = "INSERT INTO sala (numero) VALUES (?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, sala.getNumero());
            stmt.executeUpdate();
            System.out.println("✅ Sala cadastrada!");
        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar sala: " + e.getMessage());
        }
    }
}
