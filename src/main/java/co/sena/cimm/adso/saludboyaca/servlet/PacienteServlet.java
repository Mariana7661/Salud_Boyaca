package co.sena.cimm.adso.saludboyaca.servlet;

import co.sena.cimm.adso.saludboyaca.dao.PacienteDAO;
import co.sena.cimm.adso.saludboyaca.dto.Paciente;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/views/pacientes")
public class PacienteServlet extends HttpServlet {

    private PacienteDAO pacienteDAO = new PacienteDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String accion = request.getParameter("accion");
        String idParam = request.getParameter("id");

        // Lógica para eliminar
        if (accion != null && accion.equals("eliminar") && idParam != null) {
            int id = Integer.parseInt(idParam);
            pacienteDAO.eliminarPaciente(id);
            response.sendRedirect(request.getContextPath() + "/views/pacientes"); // Recargamos la lista
            return;
        }
        
        if (accion != null && accion.equals("nuevo")) {
            request.getRequestDispatcher("/views/registro-paciente.jsp").forward(request, response);
            return;
        }

        if (accion != null && accion.equals("editar")) {
        int id = Integer.parseInt(idParam);
        Paciente p = pacienteDAO.buscarPorId(id);
        request.setAttribute("paciente", p);
        request.getRequestDispatcher("/views/editar-paciente.jsp").forward(request, response);
        return;
    }

    // Si no es eliminar, simplemente listamos (lo que ya tenías)
    List<Paciente> lista = pacienteDAO.listarPacientes();
    request.setAttribute("listaPacientes", lista);
    request.getRequestDispatcher("/views/pacientes.jsp").forward(request, response);  
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Capturamos los datos básicos comunes (tanto para insertar como actualizar)
        Paciente p = new Paciente();
        p.setDocumento(request.getParameter("documento"));
        p.setNombres(request.getParameter("nombres"));
        p.setApellidos(request.getParameter("apellidos"));
        p.setEps(request.getParameter("eps"));
        p.setVeredaBarrio(request.getParameter("vereda_barrio"));
        p.setTelefono(request.getParameter("telefono"));
        p.setEmail(request.getParameter("email"));

        // 2. Procesamos la fecha (DEBE ir antes de guardar o actualizar)
        try {
            String fechaStr = request.getParameter("fecha_nacimiento");
            if (fechaStr != null && !fechaStr.isEmpty()) {
                java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
                p.setFechaNacimiento(sdf.parse(fechaStr));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 3. Revisamos qué acción realizar
        String accion = request.getParameter("accion");

        if (accion != null && accion.equals("actualizar")) {
            // Lógica de ACTUALIZAR
            int id = Integer.parseInt(request.getParameter("id"));
            p.setId(id);

            if (pacienteDAO.actualizarPaciente(p)) {
                response.sendRedirect(request.getContextPath() + "/views/pacientes");
            } else {
                request.setAttribute("error", "No se pudo actualizar el paciente");
                request.setAttribute("paciente", p); // Devolvemos el paciente para no perder los datos en el form
                request.getRequestDispatcher("/views/editar-paciente.jsp").forward(request, response);
            }
        } else {
            // Lógica de INSERTAR (por defecto si no hay acción)
            if (pacienteDAO.insertarPaciente(p)) {
                response.sendRedirect(request.getContextPath() + "/views/pacientes");
            } else {
                request.setAttribute("error", "No se pudo registrar el paciente");
                request.getRequestDispatcher("/views/registro-paciente.jsp").forward(request, response);
            }
        }
    }
}

