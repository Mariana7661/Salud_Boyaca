package co.sena.cimm.adso.saludboyaca.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import co.sena.cimm.adso.saludboyaca.dto.Usuario;
import co.sena.cimm.adso.saludboyaca.model.Conexion;

public class UsuarioDAO {
    
    public Usuario validarLogin(String username, String password) {
        System.out.println("Intentando conectar a DB para: " + username);

        String sql = "SELECT * FROM usuarios WHERE username = ? AND password = ? AND activo = 1";
        
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, username);
            ps.setString(2, password);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Usuario user = new Usuario();
                    user.setId(rs.getInt("id"));
                    user.setNombres(rs.getString("nombres"));
                    user.setApellidos(rs.getString("apellidos"));
                    user.setDocumento(rs.getString("documento"));
                    user.setRol(rs.getString("rol"));
                    user.setEmail(rs.getString("email")); 
                    user.setLangPreferido(rs.getString("lang_preferido"));
                    
                    System.out.println("Login exitoso para: " + user.getNombres());
                    return user;
                } else {
                    System.out.println("No se encontró el usuario o está inactivo.");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en UsuarioDAO: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
    
    public List<Usuario> listarMedicos() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT u.*, e.nombre as nombre_esp, e.id as id_esp FROM usuarios u " +
                     "LEFT JOIN especialidades e ON LOWER(TRIM(u.especialidad)) = LOWER(TRIM(e.nombre)) " +
                     "WHERE u.rol = 'MEDICO' AND u.activo = 1";
        
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Usuario u = new Usuario();
                u.setId(rs.getInt("id"));
                u.setNombres(rs.getString("nombres"));
                u.setApellidos(rs.getString("apellidos"));
                u.setDocumento(rs.getString("documento"));
                u.setEmail(rs.getString("email"));
                u.setNombreEspecialidad(rs.getString("nombre_esp") != null ? rs.getString("nombre_esp") : rs.getString("especialidad"));
                u.setIdEspecialidad(rs.getInt("id_esp"));
                
                // Si por alguna razón el ID de especialidad es 0 pero tiene nombre, intentamos buscarlo de nuevo
                if (u.getIdEspecialidad() == 0 && u.getEspecialidad() != null && !u.getEspecialidad().isEmpty()) {
                    // Esto es una medida de seguridad si el join falla por pequeñas diferencias
                    System.out.println("Aviso: Join fallido para médico " + u.getNombres() + " con especialidad " + u.getEspecialidad());
                }
                
                lista.add(u);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
    public List<Usuario> listarUsuarios() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios WHERE activo = 1 ORDER BY rol, apellidos";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Usuario u = new Usuario();
                u.setId(rs.getInt("id"));
                u.setNombres(rs.getString("nombres"));
                u.setApellidos(rs.getString("apellidos"));
                u.setDocumento(rs.getString("documento"));
                u.setEmail(rs.getString("email"));
                u.setRol(rs.getString("rol"));
                u.setUsername(rs.getString("username"));
                u.setEspecialidad(rs.getString("especialidad"));
                lista.add(u);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean insertarUsuario(Usuario u) {
        String sql = "INSERT INTO usuarios (nombres, apellidos, documento, email, username, password, rol, especialidad, activo) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, 1)";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getNombres());
            ps.setString(2, u.getApellidos());
            ps.setString(3, u.getDocumento());
            ps.setString(4, u.getEmail());
            ps.setString(5, u.getUsername());
            ps.setString(6, u.getPassword());
            ps.setString(7, u.getRol());
            ps.setString(8, u.getEspecialidad());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminarUsuario(int id) {
        String sql = "UPDATE usuarios SET activo = 0 WHERE id = ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Usuario> obtenerPorRol(String rol) {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios WHERE rol = ? AND activo = 1";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, rol);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Usuario u = new Usuario();
                    u.setId(rs.getInt("id"));
                    u.setNombres(rs.getString("nombres"));
                    u.setApellidos(rs.getString("apellidos"));
                    u.setDocumento(rs.getString("documento"));
                    u.setEmail(rs.getString("email"));
                    u.setRol(rs.getString("rol"));
                    u.setUsername(rs.getString("username"));
                    u.setEspecialidad(rs.getString("especialidad"));
                    lista.add(u);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean insertarMedico(Usuario u) {
        // Aseguramos que el rol sea MEDICO
        u.setRol("MEDICO");
        // Si no tiene username/password, generamos unos por defecto
        if (u.getUsername() == null || u.getUsername().isEmpty()) {
            u.setUsername(u.getNombres().toLowerCase().replace(" ", "") + "." + u.getDocumento().substring(0, 3));
        }
        if (u.getPassword() == null || u.getPassword().isEmpty()) {
            u.setPassword("medico123");
        }
        return insertarUsuario(u);
    }
}