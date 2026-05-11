package co.sena.cimm.adso.saludboyaca.servlet;

import co.sena.cimm.adso.saludboyaca.dao.UsuarioDAO;
import co.sena.cimm.adso.saludboyaca.dao.EspecialidadDAO;
import co.sena.cimm.adso.saludboyaca.dto.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/views/usuarios")
public class UsuarioServlet extends HttpServlet {

    private UsuarioDAO usuarioDAO = new UsuarioDAO();
    private EspecialidadDAO espDAO = new EspecialidadDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Usuario usuarioLogueado = (Usuario) session.getAttribute("usuarioLogueado");
        
        if (usuarioLogueado == null || !"RECEPCIONISTA".equals(usuarioLogueado.getRol())) {
            response.sendRedirect(request.getContextPath() + "/index.jsp?error=access");
            return;
        }

        String accion = request.getParameter("accion");

        if ("nuevo".equals(accion)) {
            request.setAttribute("listaEspecialidades", espDAO.listarTodas());
            request.getRequestDispatcher("/views/registro-usuario.jsp").forward(request, response);
            return;
        }
        
        if ("eliminar".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("id"));
            usuarioDAO.eliminarUsuario(id);
            response.sendRedirect(request.getContextPath() + "/views/usuarios");
            return;
        }

        List<Usuario> lista = usuarioDAO.listarUsuarios();
        request.setAttribute("listaUsuarios", lista);
        request.getRequestDispatcher("/views/gestion-usuarios.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        Usuario u = new Usuario();
        u.setNombres(request.getParameter("nombres"));
        u.setApellidos(request.getParameter("apellidos"));
        u.setDocumento(request.getParameter("documento"));
        u.setEmail(request.getParameter("email"));
        u.setRol(request.getParameter("rol"));
        u.setTelefono(request.getParameter("telefono"));
        u.setTarjetaProfesional(request.getParameter("tarjeta_profesional"));
        u.setEspecialidad(request.getParameter("especialidad"));
        
        // Generamos username y password por defecto
        String username = u.getNombres().toLowerCase().split(" ")[0] + u.getDocumento().substring(0, 3);
        u.setUsername(username);
        u.setPassword(u.getDocumento()); // Password inicial es el documento

        if (usuarioDAO.insertarUsuario(u)) {
            response.sendRedirect(request.getContextPath() + "/views/usuarios");
        } else {
            request.setAttribute("error", "Error al registrar el usuario");
            request.setAttribute("listaEspecialidades", espDAO.listarTodas());
            request.getRequestDispatcher("/views/registro-usuario.jsp").forward(request, response);
        }
    }
}
