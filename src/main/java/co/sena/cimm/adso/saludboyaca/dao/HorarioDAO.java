package co.sena.cimm.adso.saludboyaca.dao;

import co.sena.cimm.adso.saludboyaca.dto.Horario;
import co.sena.cimm.adso.saludboyaca.model.Conexion;
import java.sql.*;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class HorarioDAO {

    public boolean insertar(Horario horario) {
        String sql = "INSERT INTO horarios (id_medico, dia_semana, hora_inicio, hora_fin, max_citas) VALUES (?,?,?,?,?)";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, horario.getIdMedico());
            stmt.setInt(2, horario.getDiaSemana());
            stmt.setTime(3, Time.valueOf(horario.getHoraInicio()));
            stmt.setTime(4, Time.valueOf(horario.getHoraFin()));
            stmt.setInt(5, horario.getMaxCitas());
            int affected = stmt.executeUpdate();
            if (affected > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) horario.setId(rs.getInt(1));
                }
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    
    public boolean actualizar(Horario horario) {
        String sql = "UPDATE horarios SET id_medico=?, dia_semana=?, hora_inicio=?, hora_fin=?, max_citas=? WHERE id=?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, horario.getIdMedico());
            stmt.setInt(2, horario.getDiaSemana());
            stmt.setTime(3, Time.valueOf(horario.getHoraInicio()));
            stmt.setTime(4, Time.valueOf(horario.getHoraFin()));
            stmt.setInt(5, horario.getMaxCitas());
            stmt.setInt(6, horario.getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    public boolean eliminar(int id) {
        String sql = "DELETE FROM horarios WHERE id=?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Horario obtenerPorId(int id) {
        String sql = "SELECT * FROM horarios WHERE id=?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

 
    public List<Horario> obtenerTodos() {
        List<Horario> lista = new ArrayList<>();
        String sql = "SELECT * FROM horarios ORDER BY id_medico, dia_semana, hora_inicio";
        try (Connection conn = Conexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public List<Horario> obtenerPorMedico(int idMedico) {
        List<Horario> lista = new ArrayList<>();
        String sql = "SELECT * FROM horarios WHERE id_medico=? ORDER BY dia_semana, hora_inicio";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idMedico);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) lista.add(mapear(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

   
    public boolean existeHorario(int idMedico, int diaSemana, LocalTime horaInicio, LocalTime horaFin) {
        String sql = "SELECT COUNT(*) FROM horarios WHERE id_medico = ? AND dia_semana = ? " +
                     "AND (hora_inicio < ? AND hora_fin > ?)";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idMedico);
            stmt.setInt(2, diaSemana);
            stmt.setTime(3, Time.valueOf(horaFin));
            stmt.setTime(4, Time.valueOf(horaInicio));
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

   
    public boolean existeHorarioExcepto(int id, int idMedico, int diaSemana, LocalTime horaInicio, LocalTime horaFin) {
        String sql = "SELECT COUNT(*) FROM horarios WHERE id_medico = ? AND dia_semana = ? AND id != ? " +
                     "AND (hora_inicio < ? AND hora_fin > ?)";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idMedico);
            stmt.setInt(2, diaSemana);
            stmt.setInt(3, id);
            stmt.setTime(4, Time.valueOf(horaFin));
            stmt.setTime(5, Time.valueOf(horaInicio));
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private Horario mapear(ResultSet rs) throws SQLException {
        Horario h = new Horario();
        h.setId(rs.getInt("id"));
        h.setIdMedico(rs.getInt("id_medico"));
        h.setDiaSemana(rs.getInt("dia_semana"));
        Time hi = rs.getTime("hora_inicio");
        if (hi != null) h.setHoraInicio(hi.toLocalTime());
        Time hf = rs.getTime("hora_fin");
        if (hf != null) h.setHoraFin(hf.toLocalTime());
        h.setMaxCitas(rs.getInt("max_citas"));
        return h;
    }
}