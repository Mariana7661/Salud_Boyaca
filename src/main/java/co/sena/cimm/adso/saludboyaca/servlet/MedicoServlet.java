package co.sena.cimm.adso.saludboyaca.servlet;

import co.sena.cimm.adso.saludboyaca.dao.UsuarioDAO;
import co.sena.cimm.adso.saludboyaca.dao.EspecialidadDAO;
import co.sena.cimm.adso.saludboyaca.dto.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/views/medicos")
public class MedicoServlet extends HttpServlet {

    private UsuarioDAO usuarioDAO = new UsuarioDAO();
    private EspecialidadDAO espDAO = new EspecialidadDAO(); 

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String accion = request.getParameter("accion");

        if ("nuevo".equals(accion)) {
            request.setAttribute("listaEspecialidades", espDAO.listarTodas());
            request.getRequestDispatcher("registro-medico.jsp").forward(request, response);
            return;
        }

        // Listamos los usuarios con rol MEDICO
        List<Usuario> lista = usuarioDAO.listarMedicos();
        request.setAttribute("listaMedicos", lista);
        request.getRequestDispatcher("medicos.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        Usuario u = new Usuario();
        u.setNombres(request.getParameter("nombres"));
        u.setApellidos(request.getParameter("apellidos"));
        u.setDocumento(request.getParameter("documento"));
        u.setTarjetaProfesional(request.getParameter("tarjeta_profesional"));
        u.setEmail(request.getParameter("email"));
        u.setTelefono(request.getParameter("telefono"));
        u.setIdEspecialidad(Integer.parseInt(request.getParameter("id_especialidad")));

        if (usuarioDAO.insertarMedico(u)) {
            response.sendRedirect("medicos");
        } else {
            request.setAttribute("error", "No se pudo registrar el médico en el sistema de usuarios");
            doGet(request, response);
        }
    }
}