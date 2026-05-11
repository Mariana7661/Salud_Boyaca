package co.sena.cimm.adso.saludboyaca.servlet;

import co.sena.cimm.adso.saludboyaca.dao.CitaDAO;
import co.sena.cimm.adso.saludboyaca.dao.PacienteDAO;
import co.sena.cimm.adso.saludboyaca.dto.Cita;
import co.sena.cimm.adso.saludboyaca.dto.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/views/dashboard")
public class DashboardServlet extends HttpServlet {

    private CitaDAO citaDAO = new CitaDAO();
    private PacienteDAO pacienteDAO = new PacienteDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");

        Integer idMedico = null;
        if (usuario != null && "MEDICO".equals(usuario.getRol())) {
            idMedico = usuario.getId();
        }

        int citasHoy = citaDAO.contarCitasHoy(idMedico);
        int citasPendientes = citaDAO.contarCitasPendientes(idMedico);
        int citasMes = citaDAO.contarCitasMes(idMedico);
        int totalPacientes = pacienteDAO.contarPacientes();
        List<Cita> proximasCitas = citaDAO.listarCitasNoAtendidas(idMedico);

        request.setAttribute("citasHoy", citasHoy);
        request.setAttribute("citasPendientes", citasPendientes);
        request.setAttribute("citasMes", citasMes);
        request.setAttribute("totalPacientes", totalPacientes);
        request.setAttribute("proximasCitas", proximasCitas);

        request.getRequestDispatcher("/views/dashboard.jsp").forward(request, response);
    }
}
