package dao;

import model.Reserva;
import java.sql.*;
import dao.ConnectionFactory;
public class ReservaDAO {
    public void cadastrar(Reserva reserva) {
        String sql = """
            INSERT INTO reservas (data_reserva, hora_inicio, hora_fim, sala_id, user_id)
            VALUES (?, ?, ?, ?, ?)
        """;

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDate(1, reserva.getDataReserva());
            stmt.setTime(2, reserva.getHoraInicio());
            stmt.setTime(3, reserva.getHoraFim());
            stmt.setInt(4, reserva.getSalaId());
            stmt.setInt(5, reserva.getUserId());
            stmt.executeUpdate();
            System.out.println("✅ Reserva cadastrada!");
        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar reserva: " + e.getMessage());
        }
    }
}
