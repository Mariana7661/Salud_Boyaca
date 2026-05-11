package co.sena.cimm.adso.saludboyaca.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import co.sena.cimm.adso.saludboyaca.dto.Cita;
import co.sena.cimm.adso.saludboyaca.model.Conexion;

public class CitaDAO {

    public List<Cita> listarCitas() {
        return buscarCitas(null, null, null);
    }
    
    public List<Cita> listarCitasNoAtendidas() {
        return listarCitasNoAtendidas(null);
    }

    public List<Cita> listarCitasNoAtendidas(Integer idMedico) {
        List<Cita> lista = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
            "SELECT c.*, p.nombres as paciente_nom, p.apellidos as paciente_ape, " +
            "u.nombres as medico_nom, u.apellidos as medico_ape, e.nombre as especialidad_nom " +
            "FROM citas c " +
            "JOIN pacientes p ON c.id_paciente = p.id " +
            "JOIN usuarios u ON c.id_medico = u.id " +
            "JOIN especialidades e ON c.id_especialidad = e.id " +
            "WHERE c.estado != 'ATENDIDA' "
        );
        
        if (idMedico != null) {
            sql.append(" AND c.id_medico = ? ");
        }
        
        sql.append(" ORDER BY c.fecha_cita DESC");
        
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql.toString())) {
            
            if (idMedico != null) {
                ps.setInt(1, idMedico);
            }
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Cita cita = new Cita();
                    cita.setId(rs.getInt("id"));
                    cita.setIdPaciente(rs.getInt("id_paciente"));
                    cita.setIdMedico(rs.getInt("id_medico"));
                    cita.setIdEspecialidad(rs.getInt("id_especialidad"));
                    cita.setFechaCita(rs.getDate("fecha_cita"));
                    cita.setHoraCita(rs.getString("hora_cita"));
                    cita.setMotivo(rs.getString("motivo"));
                    cita.setEstado(rs.getString("estado"));
                    cita.setNombrePaciente(rs.getString("paciente_nom") + " " + rs.getString("paciente_ape"));
                    cita.setNombreMedico(rs.getString("medico_nom") + " " + rs.getString("medico_ape"));
                    cita.setNombreEspecialidad(rs.getString("especialidad_nom"));
                    lista.add(cita);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public List<Cita> buscarCitas(String nombre, String fecha, String estado) {
        List<Cita> lista = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
            "SELECT c.*, p.nombres as paciente_nom, p.apellidos as paciente_ape, " +
            "u.nombres as medico_nom, u.apellidos as medico_ape, e.nombre as especialidad_nom " +
            "FROM citas c " +
            "JOIN pacientes p ON c.id_paciente = p.id " +
            "JOIN usuarios u ON c.id_medico = u.id " +
            "JOIN especialidades e ON c.id_especialidad = e.id WHERE 1=1 "
        );

        if (nombre != null && !nombre.trim().isEmpty()) {
            sql.append(" AND p.nombres LIKE ?");
        }
        if (fecha != null && !fecha.trim().isEmpty()) {
            sql.append(" AND c.fecha_cita = ?");
        }
        if (estado != null && !estado.trim().isEmpty()) {
            sql.append(" AND c.estado = ?");
        }

        sql.append(" ORDER BY c.fecha_cita DESC");

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql.toString())) {

            int i = 1;
            if (nombre != null && !nombre.trim().isEmpty()) {
                ps.setString(i++, nombre + "%"); 
            }
            if (fecha != null && !fecha.trim().isEmpty()) {
                ps.setString(i++, fecha);
            }
            if (estado != null && !estado.trim().isEmpty()) {
                ps.setString(i++, estado);
            }
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Cita cita = new Cita();
                    cita.setId(rs.getInt("id"));
                    cita.setIdPaciente(rs.getInt("id_paciente"));
                    cita.setIdMedico(rs.getInt("id_medico"));
                    cita.setIdEspecialidad(rs.getInt("id_especialidad"));
                    cita.setFechaCita(rs.getDate("fecha_cita"));
                    cita.setHoraCita(rs.getString("hora_cita"));
                    cita.setMotivo(rs.getString("motivo"));
                    cita.setEstado(rs.getString("estado"));
                    cita.setNombrePaciente(rs.getString("paciente_nom") + " " + rs.getString("paciente_ape"));
                    cita.setNombreMedico(rs.getString("medico_nom") + " " + rs.getString("medico_ape"));
                    cita.setNombreEspecialidad(rs.getString("especialidad_nom"));
                    lista.add(cita);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public List<Cita> buscarCitasPorDocumento(String documento) {
        return buscarCitasPorDocumento(documento, null);
    }

    public List<Cita> buscarCitasPorDocumento(String documento, String estado) {
        List<Cita> lista = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
            "SELECT c.*, p.nombres as paciente_nom, p.apellidos as paciente_ape, " +
            "u.nombres as medico_nom, u.apellidos as medico_ape, e.nombre as especialidad_nom " +
            "FROM citas c " +
            "JOIN pacientes p ON c.id_paciente = p.id " +
            "JOIN usuarios u ON c.id_medico = u.id " +
            "JOIN especialidades e ON c.id_especialidad = e.id " +
            "WHERE p.documento = ? "
        );

        if (estado != null && !estado.isEmpty()) {
            sql.append("AND c.estado = ? ");
        } else {
            sql.append("AND c.estado IN ('PROGRAMADA', 'CONFIRMADA') ");
        }

        sql.append("ORDER BY c.fecha_cita DESC");

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql.toString())) {

            int i = 1;
            ps.setString(i++, documento);
            if (estado != null && !estado.isEmpty()) {
                ps.setString(i++, estado);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Cita cita = new Cita();
                    cita.setId(rs.getInt("id"));
                    cita.setFechaCita(rs.getDate("fecha_cita"));
                    cita.setHoraCita(rs.getString("hora_cita"));
                    cita.setMotivo(rs.getString("motivo"));
                    cita.setEstado(rs.getString("estado"));
                    cita.setNombrePaciente(rs.getString("paciente_nom") + " " + rs.getString("paciente_ape"));
                    cita.setNombreMedico(rs.getString("medico_nom") + " " + rs.getString("medico_ape"));
                    cita.setNombreEspecialidad(rs.getString("especialidad_nom"));
                    lista.add(cita);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean insertarCita(Cita c) {
        String sql = "INSERT INTO citas (id_paciente, id_medico, id_especialidad, fecha_cita, hora_cita, motivo, estado, id_registrado_por, fecha_registro) " +
                     "VALUES (?, ?, ?, ?, ?, ?, 'PROGRAMADA', ?, NOW())";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, c.getIdPaciente());
            ps.setInt(2, c.getIdMedico());
            ps.setInt(3, c.getIdEspecialidad());
            ps.setDate(4, new java.sql.Date(c.getFechaCita().getTime()));
            ps.setString(5, c.getHoraCita());
            ps.setString(6, c.getMotivo());
            ps.setInt(7, c.getIdRegistradoPor()); 
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean cambiarEstado(int idCita, String nuevoEstado) {
        String sql = "UPDATE citas SET estado = ? WHERE id = ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nuevoEstado);
            ps.setInt(2, idCita);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public Cita buscarCitasPorId(int id) {
        Cita cita = null;
        String sql = "SELECT c.*, " +
                     "p.nombres as paciente_nom, p.apellidos as paciente_ape, " +
                     "u.nombres as medico_nom, u.apellidos as medico_ape, " +
                     "e.nombre as especialidad_nom " +
                     "FROM citas c " +
                     "JOIN pacientes p ON c.id_paciente = p.id " +
                     "JOIN usuarios u ON c.id_medico = u.id " +
                     "JOIN especialidades e ON c.id_especialidad = e.id " +
                     "WHERE c.id = ?";

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    cita = new Cita();
                    cita.setId(rs.getInt("id"));
                    cita.setIdPaciente(rs.getInt("id_paciente"));
                    cita.setIdMedico(rs.getInt("id_medico"));
                    cita.setIdEspecialidad(rs.getInt("id_especialidad"));
                    cita.setFechaCita(rs.getDate("fecha_cita"));
                    cita.setHoraCita(rs.getString("hora_cita"));
                    cita.setMotivo(rs.getString("motivo"));
                    cita.setEstado(rs.getString("estado"));
                    cita.setNombrePaciente(rs.getString("paciente_nom") + " " + rs.getString("paciente_ape"));
                    cita.setNombreMedico(rs.getString("medico_nom") + " " + rs.getString("medico_ape"));
                    cita.setNombreEspecialidad(rs.getString("especialidad_nom"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cita;
    }

    public int contarCitasHoy() {
        return contarCitasHoy(null);
    }

    public int contarCitasHoy(Integer idMedico) {
        int count = 0;
        String sql = "SELECT COUNT(*) FROM citas WHERE DATE(fecha_cita) = CURDATE()";
        if (idMedico != null) {
            sql += " AND id_medico = ?";
        }
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (idMedico != null) {
                ps.setInt(1, idMedico);
            }
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    count = rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return count;
    }

    public int contarCitasPendientes() {
        return contarCitasPendientes(null);
    }

    public int contarCitasPendientes(Integer idMedico) {
        int count = 0;
        String sql = "SELECT COUNT(*) FROM citas WHERE estado IN ('PROGRAMADA', 'CONFIRMADA')";
        if (idMedico != null) {
            sql += " AND id_medico = ?";
        }
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (idMedico != null) {
                ps.setInt(1, idMedico);
            }
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    count = rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return count;
    }

    public int contarCitasMes() {
        return contarCitasMes(null);
    }

    public int contarCitasMes(Integer idMedico) {
        int count = 0;
        String sql = "SELECT COUNT(*) FROM citas WHERE MONTH(fecha_cita) = MONTH(CURDATE()) AND YEAR(fecha_cita) = YEAR(CURDATE())";
        if (idMedico != null) {
            sql += " AND id_medico = ?";
        }
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (idMedico != null) {
                ps.setInt(1, idMedico);
            }
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    count = rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return count;
    }

    public List<Cita> listarCitasPorFecha(java.util.Date fecha, Integer idMedico) {
        List<Cita> lista = new ArrayList<>();
        String sql = "SELECT c.*, p.nombres as paciente_nom, p.apellidos as paciente_ape, " +
                     "u.nombres as medico_nom, u.apellidos as medico_ape, e.nombre as especialidad_nom " +
                     "FROM citas c " +
                     "JOIN pacientes p ON c.id_paciente = p.id " +
                     "JOIN usuarios u ON c.id_medico = u.id " +
                     "JOIN especialidades e ON c.id_especialidad = e.id " +
                     "WHERE DATE(c.fecha_cita) = DATE(?) ";
        
        if (idMedico != null) {
            sql += " AND c.id_medico = ? ";
        }
        
        sql += " ORDER BY c.hora_cita ASC";
        
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setDate(1, new java.sql.Date(fecha.getTime()));
            if (idMedico != null) {
                ps.setInt(2, idMedico);
            }
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Cita cita = new Cita();
                    cita.setId(rs.getInt("id"));
                    cita.setFechaCita(rs.getDate("fecha_cita"));
                    cita.setHoraCita(rs.getString("hora_cita"));
                    cita.setMotivo(rs.getString("motivo"));
                    cita.setEstado(rs.getString("estado"));
                    cita.setNombrePaciente(rs.getString("paciente_nom") + " " + rs.getString("paciente_ape"));
                    cita.setNombreMedico(rs.getString("medico_nom") + " " + rs.getString("medico_ape"));
                    cita.setNombreEspecialidad(rs.getString("especialidad_nom"));
                    lista.add(cita);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean actualizarCita(Cita c) {
        String sql = "UPDATE citas SET id_paciente=?, id_medico=?, id_especialidad=?, fecha_cita=?, hora_cita=?, motivo=?, estado=? WHERE id=?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, c.getIdPaciente());
            ps.setInt(2, c.getIdMedico());
            ps.setInt(3, c.getIdEspecialidad());
            ps.setDate(4, new java.sql.Date(c.getFechaCita().getTime()));
            ps.setString(5, c.getHoraCita());
            ps.setString(6, c.getMotivo());
            ps.setString(7, c.getEstado());
            ps.setInt(8, c.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
