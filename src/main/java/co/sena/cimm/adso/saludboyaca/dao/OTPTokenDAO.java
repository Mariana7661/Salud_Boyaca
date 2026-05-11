package co.sena.cimm.adso.saludboyaca.dao;

import co.sena.cimm.adso.saludboyaca.model.Conexion;
import java.sql.*;

public class OTPTokenDAO {
    
    public void guardarToken(int idUsuario, String codigo) throws SQLException {
        String sql = "INSERT INTO otp_tokens (id_usuario, codigo, expira_en) VALUES (?, ?, DATE_ADD(NOW(), INTERVAL 5 MINUTE))";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            ps.setString(2, codigo);
            ps.executeUpdate();
        }
    }

    public boolean validarToken(int idUsuario, String codigo) throws SQLException {
        String sql = "SELECT * FROM otp_tokens WHERE id_usuario = ? AND codigo = ? AND usado = 0 AND expira_en > NOW()";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            ps.setString(2, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    marcarComoUsado(rs.getInt("id"));
                    return true;
                }
            }
        }
        return false;
    }

    private void marcarComoUsado(int id) throws SQLException {
        String sql = "UPDATE otp_tokens SET usado = 1 WHERE id = ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}